import sbt.*

object AppDependencies {

  val bootstrapVersion         = "10.10.0"
  private val hmrcMongoVersion = "2.15.0"

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc"       %% "bootstrap-frontend-play-30"            % bootstrapVersion,
    "uk.gov.hmrc"       %% "play-conditional-form-mapping-play-30" % "3.5.0",
    "uk.gov.hmrc"       %% "play-frontend-hmrc-play-30"            % "13.19.0",
    "org.typelevel"     %% "cats-core"                             % "2.13.0",
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"                    % hmrcMongoVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % bootstrapVersion % Test,
    "org.jsoup"          % "jsoup"                  % "1.22.2",
    "org.scalatestplus" %% "mockito-4-11"           % "3.2.18.0"       % Test, 
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"     % hmrcMongoVersion
  )
}
