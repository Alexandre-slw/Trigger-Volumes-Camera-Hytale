import groovy.json.JsonSlurper

val modManifest = JsonSlurper().parse(file("src/main/resources/manifest.json")) as Map<*, *>

version = modManifest["Version"] as String
group = "gg.alexandre"

tasks.jar {
    val serverVersion = (modManifest["ServerVersion"] as String).removePrefix(">=").substringBefore(' ')
    archiveFileName.set("${modManifest["Name"]}-${modManifest["Version"]}-Hytale-${serverVersion}.jar")
}