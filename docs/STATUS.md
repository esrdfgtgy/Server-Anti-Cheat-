# Implementation status — 1.0.0 foundation

This is a clean project, not a continuation of any earlier repository.

## Present in this source package
- Forge 1.21.10 / Forge 60.1.18 project metadata and Java 21 toolchain.
- Forge mod entry point and persistent common configuration file.
- Conservative, pure-Java evidence aggregation core.
- Dependency-free smoke test for the evidence aggregation rules.
- GitHub Actions build workflow.

## Not implemented yet (do not advertise as working)
- Minecraft event hooks and live player movement/combat/mining collection.
- Fly, speed, reach, KillAura, autoclicker, X-ray, ESP, FastBreak, and macro detectors.
- Case storage, admin commands, punishment ladder, player appeals.
- Client settings screen, warning GUI, TAB panel, name tags.
- Screenshot-consent flow and Rubika/Discord integration.
- Cross-version support. This package targets Forge 1.21.10 only.

## Safety defaults
- `testMode=true` and `logOnly=true` by default.
- A single observation cannot produce a reportable decision.
- The core scorer is not connected to Minecraft events yet, so no live detection or punishment is active.

## Local smoke test
Compile only the standalone core classes and run its self-test:

```bash
mkdir -p out
javac -d out src/main/java/com/craftlabs/serveranticheat/core/*.java src/test/java/com/craftlabs/serveranticheat/core/EvidenceScorerSelfTest.java
java -cp out com.craftlabs.serveranticheat.core.EvidenceScorerSelfTest
```

## Forge build
Use Java 21 and run `gradle build` (or `gradlew build` after adding the official Gradle wrapper). The Forge build requires internet access to resolve Forge/Minecraft dependencies.
