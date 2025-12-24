package domain

case class User(id: Long, name: String, email: String) derives upickle.default.ReadWriter

object User extends SQLSyntaxSupport[User]{
  override val tableName = "users"
  
  def apply(rs: WrappedResultSet): User =
    User(rs.long("id"), rs.string("name"), rs.string("email"))
}