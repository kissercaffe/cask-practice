package infra.db

object DBInit{
  def setup(): Unit =
    Class.forName("com.mysql.cj.jdbc.Driver")
    ConnectionPool.singleton(
      url = "jdbc:mysql://localhost:3306/caskdev?useSSL=false&allowPublicKeyRetrieval=true",
      user = "caskdev",
      password = "caskdev"
    )
    GlobalSettings.loggingSQLAndTime = LoggingSQLAndTimeSettings(
      enabled = true,
      singleLineMode = true
    )
}