# White Stone

Standalone Fabric mod project for Minecraft Java 1.21.11.

## Project identity
- Mod ID: `whitestone`
- Display name: `White Stone`
- Java: 21
- Minecraft: 1.21.11
- Fabric Loader dependency: `>=0.18.0`

## Build
Open this folder as a Gradle project in IntelliJ IDEA or another Gradle-compatible IDE, use JDK 21, then run:

```bash
./gradlew build
```

On Windows:

```bat
gradlew.bat build
```

The compiled mod will be placed in `build/libs/` after Gradle has downloaded its dependencies.

## Current stage
The project skeleton and item texture/model resource paths are prepared. The next step is registering the item in Java, then adding its health and fire-resistance abilities and the `/stones give white` command.
