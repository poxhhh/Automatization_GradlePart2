plugins {
    id("java")
    id("report-plugin")
}

group = "ua.pr3"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("checkReportFile") {
    doLast {
        val fileReport = file("report.txt")
        if (fileReport.exists()) {
            println("Report file exists.")
        } else {
            println("Report file does not exist.")
        }
    }
}