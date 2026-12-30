# Creeper AI Updated (UNOFFICIAL)

A wall can hide you from sight, but a creeper may still track you and blast a way through if it cannot reach you. This unofficial Fabric port brings back SrGnis' configurable creeper behavior for Minecraft 1.21.1.

## Protecting your builds

**Back up your world before enabling this mod.** The defaults allow wall breaches and fiery explosions and give naturally spawned creepers a 30% chance of being charged. Turning off `mobGriefing` disables the special wall breach and explosion fires. Ordinary close-range explosions can still hurt entities.

## Setup

Use Java 21 and Fabric Loader 0.16.14 or newer. Install on your server or in your single-player instance. Stop the game before editing `config/creeperaiupdated.json`. You can adjust tracking and breaching distances, the height range for breach-capable spawns, jumping, fire and charged spawn chance.

## Changes and testing

The port selects vanilla goals by type rather than relying on their position in a list. On a dedicated server a creeper acquired a player behind a dirt wall. With mob griefing enabled the wall broke. With it disabled the wall and creeper remained intact. The server reported a base follow range of 32 blocks. Client play, charged spawn frequency, jumping and fire spread have not been verified.

## Build

Run `gradle build` with Java 21 and Gradle 8.14.3. Find the remapped JAR in build/libs. Port changes by JustHari01 on 2026-12-30 include new metadata, icon, mixin configuration and build scripts.

## Credits and source

[Original mod](https://www.curseforge.com/minecraft/mc-mods/creeper-ai-updated) by SrGnis. Based on the [archived Fabric source](https://github.com/SrGnis/Creeper_AI_Updated/tree/25c57f581f935ec09c267df0dcd43c5d7bf7cb17/fabric). This independent port follows the repository GPLv3 license. [Source, build files and issues](https://github.com/JustHari01/Creeper-AI-Updated-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon preparation and documentation.
