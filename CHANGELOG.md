# Changelog

All notable changes to this project are documented here. Format follows Keep a Changelog; this
project uses semantic versioning.

## [1.0.1] - 2026-12-04

### Fixed

- Published the verified client-only companion artifact with the GitHub Actions build path fixed
  to use its downloaded, hash-pinned Deep Space dependency.
- The code fix remains exactly the targeted `GL_ALWAYS` (519) to `GL_LEQUAL` (515) surface-sun
  depth-test replacement; no other Deep Space or Veil behavior is changed.

### Compatibility

- Minecraft `1.21.1`, NeoForge `21.1.268`.
- Requires the original Deep Space (Unofficial Port) `1.0.1` and its Veil client dependency; the
  upstream JAR is not bundled or replaced.
- Client-side only. The server does not install or require this companion.
- Veil-removal work is not part of this release.

### Verification

- GitHub Actions builds the exact pinned upstream input from `vendor/deepspace-1.0.1.jar` and runs
  the packaged-JAR gate before creating the release.
- A client launch is reported separately when the matching client runtime is available; build and
  bytecode evidence alone do not claim visual symptom closure.

## [1.0.0] - 2026-12-04 (superseded)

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

- Local candidate build only; this tag was superseded after its CI dependency-path gate failed.
- Packaged JAR gate checks client metadata, mixin config, LEQUAL `515`, no `GL_ALWAYS` `519` in the
  fix class, no bundled Deep Space implementation classes, and reproducible JAR settings.
- A client launch is reported separately when the matching client runtime is available; build and
  bytecode evidence alone do not claim visual symptom closure.
