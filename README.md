# Stun Slam

A Fabric client-side test mod for Minecraft Java Edition 1.21.11.

## Scope

This repository is a local test harness. The keybind runs a simulated axe-to-mace sequence, reports detected hotbar slots for diagnostics, and can simulate a configurable failure rate. It does not send attack/use clicks, change the selected hotbar slot, automate combat, or attempt to avoid server anti-cheat.

## Development

- Minecraft: 1.21.11
- Loader: Fabric
- Language: Java
- IDE: IntelliJ IDEA

Open this project as a Gradle project. Run the client with the Gradle `runClient` task.

## Test behavior

Press the configured Stun Slam test key while in a world to run the local simulation and print its result to the log. The simulation is intentionally non-invasive: it does not perform gameplay actions.
