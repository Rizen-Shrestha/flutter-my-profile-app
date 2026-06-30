import com.android.build.gradle.AppExtension

val android = project.extensions.getByType(AppExtension::class.java)

android.apply {
    flavorDimensions("app")

    productFlavors {
        create("dev") {
            dimension = "app"
            applicationId = "com.islington.rizen_app.dev"
            resValue(type = "string", name = "app_name", value = "MyApp - Dev")
        }
        create("staging") {
            dimension = "app"
            applicationId = "com.islington.rizen_app.staging"
            resValue(type = "string", name = "app_name", value = "MyApp - Staging")
        }
        create("prod") {
            dimension = "app"
            applicationId = "com.islington.rizen_app.prod"
            resValue(type = "string", name = "app_name", value = "MyApp - Prod")
        }
    }

    buildFeatures.resValues = true
}