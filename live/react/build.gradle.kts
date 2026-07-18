plugins {
    kotlin("multiplatform")
    id("tz.co.asoft.library")
}

description = "An extension of the Live<T> targeted for react"

kotlin {
    js { browserLib() }
    sourceSets {
        val jsMain by getting {
            dependencies {
                api(projects.cinematicLiveCore)
                api(project.dependencies.platform(kotlinw.bom))
                api(kotlinw.react.core)
            }
        }
    }
}