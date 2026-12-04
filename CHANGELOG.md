# Changelog

All notable changes to this project are documented here. Format follows Keep a Changelog; this
project uses semantic versioning.

## [1.0.0] - 2026-12-04

### Fixed

- Added `SurfaceSunDepthTestMixin`, a client-only NeoForge Mixin targeting Deep Space (Unofficial
  Port) 1.0.1's `SunRenderer` static initializer.
- Replaces only the surface sun depth-test constant `GL_ALWAYS` (519) with `GL_LEQUAL` (515).
  Sun geometry, texture, size, placement, bloom, galaxy suns, and all other upstream render state
  remain unchanged.

### Compatibility

- Minecraft `1.21.1`, NeoForge `21.1.268`.
- Requires the original Deep Space (Unofficial Port) `1.0.1` and its Veil client dependency; the
  upstream JAR is not bundled or replaced.
- Client-side only. The server does not install or require this companion.
- Veil-removal work is not part of this release.

### Verification

- Built by GitHub Actions from the tagged source commit.
- Packaged JAR gate checks client metadata, mixin config, LEQUAL `515`, no `GL_ALWAYS` `519` in the
  fix class, no bundled Deep Space implementation classes, and reproducible JAR settings.
- A client launch is reported separately when the matching client runtime is available; build and
  bytecode evidence alone do not claim visual symptom closure.
