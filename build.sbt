val scala3Version = "3.7.4"

lazy val root = project
  .in(file("."))
  .settings(
    name := "cask-practice",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      "com.lihaoyi" %% "cask" % "0.11.3",
      "org.scalikejdbc" %% "scalikejdbc" % "4.3.5",
      "mysql" % "mysql-connector-java" % "8.0.33",
      "com.lihaoyi" %% "upickle" % "4.4.1", // JSON処理用
      "ch.qos.logback" % "logback-classic" % "1.5.22",
      "org.scalameta" %% "munit" % "1.0.0" % Test
    ),
    run / fork := true,
    run / connectInput := true
  )
