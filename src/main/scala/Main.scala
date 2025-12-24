// src/main/scala/Main.scala
package app
import scalikejdbc.*
import cask.*
import infra.db.DBInit
import domain.User


// Cask ルーティング
object Apiroutes extends cask.MainRoutes:
  DBInit.setup()
  
  @cask.get("/users")
  def listUsers(): cask.Response[String] =
    val users = DB.readOnly { implicit session =>
      sql"SELECT id, name, email FROM users"
        .map(User.apply)
        .list
        .apply()
    }
    cask.Response(
      upickle.default.write(users),
      headers = Seq("Content-Type" -> "application/json")
    )

  @cask.get("/users/:id")
  def getUser(id: Long): cask.Response[String] =
    val userOpt = DB.readOnly { implicit session =>
      sql"SELECT id, name, email FROM users WHERE id = $id"
        .map(User.apply)
        .single
        .apply()
    }
    userOpt match
      case Some(user) =>
        cask.Response(
          upickle.default.write(user),
          headers = Seq("Content-Type" -> "application/json")
        )
      case None =>
        cask.Response("""{"error": "Not found"}""", statusCode = 404)

  @cask.postJson("/users")
  def createUser(name: String, email: String): cask.Response[String] =
    val id = DB.localTx { implicit session =>
      sql"INSERT INTO users (name, email) VALUES ($name, $email)"
        .updateAndReturnGeneratedKey
        .apply()
    }
    cask.Response(
      upickle.default.write(User(id, name, email)),
      statusCode = 201,
      headers = Seq("Content-Type" -> "application/json")
    )
    
  initialize()

