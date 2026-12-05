# Deep Space Surface Sun Fix

Standalone, client-side-only NeoForge 1.21.1 companion patch for **Deep Space (Unofficial Port) 1.0.1**.

## Fix

Deep Space's replacement overworld sun creates its surface render types with the Veil depth-test
shard `deepspace_surface_sun_always` (`GL_ALWAYS`, 519). That makes the sun draw through terrain
and structures. This companion changes only that surface depth test to `GL_LEQUAL` (515), so
terrain occludes the sun normally.

The patch does not change sun size, texture, placement, bloom, galaxy suns, Veil, Sable, or any
other Deep Space behavior. The original Deep Space jar stays installed and is required; this jar
is a companion, not a replacement or fork.

The Mixin targets the one `DepthTestStateShard(String, int)` constructor call in `SunRenderer.<clinit>`
and changes only its depth-function argument; the shard name and all other arguments remain upstream.

## Compatibility

- Minecraft `1.21.1`
- NeoForge `21.1.268`
- Deep Space (Unofficial Port) `1.0.1` (CurseForge project `1723566`, file `9088209`)
- Veil `4.5.x` as required by the target Deep Space client
- License: LGPL-3.0-or-later

Deep Space file reference:
<https://www.curseforge.com/minecraft/mc-mods/deep-space-unofficial-port/download/9088209>

Veil remains required because Deep Space's sun renders through Veil. This project does **not**
remove or replace Veil; the separate Veil-removal idea is out of scope.

## Install

Put both the original `deepspace-1.0.1.jar` and this companion jar in the **client** `mods/`
directory. Do not install this companion on the server. The server does not require it.

The release artifact is named:

```text
deepspacesunfix-1.21.1-1.0.2.jar
```

## Build

The build pins the exact Deep Space 1.0.1 file by filename and SHA-256, but never bundles or
redistributes that third-party jar. Set `deep_space_jar` in `gradle.properties` to your local
copy, then run with Java 21:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
./gradlew clean build --no-daemon
```

The packaged-artifact gate checks the client metadata, mixin config, LEQUAL constant, absence of
upstream Deep Space implementation classes, and reproducible JAR settings.

## Verification status

The release notes record the exact build, packaged-JAR bytecode/constant evidence, artifact hash,
and whether a disposable client launch was available. A successful build proves packaging; it does
not by itself prove the rendered symptom without a client-path run.
