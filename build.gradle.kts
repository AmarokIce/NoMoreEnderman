plugins {
  id("java")
}

group = "club.someoneice.nomoreenderman"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()

  maven {
    name = "LeavesMC"
    url = uri("https://repo.leavesmc.org/snapshots")
  }
}

dependencies {
  implementation("org.leavesmc.leaves:leaves-api:1.21.8-R0.1-SNAPSHOT")
}

tasks.test {
  useJUnitPlatform()
}