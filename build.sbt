enablePlugins(ScalaJSPlugin)

name := "Thinking about Programming"

// Scala 3.9 is the current Long Term Support release line
scalaVersion := "3.9.0"

// This is an application with a main method
scalaJSUseMainModuleInitializer := true

// Needed while we depend on a -SNAPSHOT version of Veautiful
resolvers += Resolver.sonatypeCentralSnapshots

// For Lava Maze and Circuits Up!
resolvers += "jitpack" at "https://jitpack.io"

val veautifulVersion = "0.4.0-SNAPSHOT"

libraryDependencies ++= Seq(
  "com.wbillingsley" %% "doctacular" % veautifulVersion,
  "com.wbillingsley" %% "scatter" % veautifulVersion,

  // From JitPack. These only need a single %, as they are top-level projects there. They are pinned to a commit, so
  // that this site only changes version when we choose to.
  "com.github.wbillingsley" % "lavamaze" % "de67885fed",
  "com.github.theintelligentbook" % "circuitsup" % "62ecc7545d"
)

val deployScript = taskKey[Unit]("Copies the fullOptJS script to deployscripts/")
val fastDeploy = taskKey[Unit]("Copies the fastOptJS script to deployscripts/")

// Used by GitHub Actions to get the script out from the .gitignored target directory
// Don't run it locally, or you'll find the script gets loaded twice in index.html!
// These mustn't be cached (sbt 2 caches tasks by default), or the file might not be copied.
deployScript := Def.uncached {
  val opt = (Compile / fullOptJS).value
  IO.copyFile(opt.data, new java.io.File("deployscripts/compiled.js"))
}

fastDeploy := Def.uncached {
  val opt = (Compile / fastOptJS).value
  IO.copyFile(opt.data, new java.io.File("deployscripts/compiled.js"))
}
