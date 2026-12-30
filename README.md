# Server Anti-Cheat 1.0.0 — Craft Labs

A clean Forge mod project for Minecraft **1.21.10**, using **Forge 60.1.18** and **Java 21**.

> Important: this is the first engineering foundation, not a finished anti-cheat. Live detection modules and the in-game settings screen are not implemented yet. See [`docs/STATUS.md`](docs/STATUS.md) before treating any feature as available.

## Build
1. Install a 64-bit Java 21 JDK.
2. Open this folder as a Gradle project, or run `gradle build` where Gradle is installed.
3. The Forge build downloads dependencies from official repositories and needs internet access.
4. The output JAR is placed in `build/libs/`.

The project includes a GitHub Actions workflow that builds the project and publishes the JAR as an Actions artifact.

## Configuration
On first launch, Forge creates `serveranticheat-common.toml` in the config directory. Defaults are deliberately safe:
- test mode enabled
- log-only enabled
- minimum confidence 85
- movement/combat/mining toggles enabled as configuration flags only; live detectors are not connected yet

## Current scope
The evidence scorer is a standalone tested foundation. It is intentionally not connected to live Minecraft events until each detector has appropriate context and false-positive tests.
