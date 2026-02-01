# Java 21 Minimal App

This is a minimal Java 21 application with a `main` method.

Build and run (PowerShell / CMD):

```powershell
javac -d out src/Main.java
java -cp out Main
```

If you have Java 21 installed, the program prints `Hello Java 21!`.

Gradle
------

This project includes a `build.gradle` so you can add dependencies and run the app with Gradle.

Run with a system Gradle installation:

```powershell
gradle run
```

If you prefer the Gradle wrapper, generate it locally with `gradle wrapper` and then use:

```powershell
./gradlew run
```

Build a JAR:

```powershell
gradle clean build
```
