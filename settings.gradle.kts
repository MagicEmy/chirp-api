pluginManagement {
    includeBuild("build-logic")
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "chirp-api"

include("app")
include("user")
include("chat")
include("notification")
include("common")