# Changelog

Changes introduced by this revival port. The original project's own history lives in the original repository ([jaquadro/OrePlus](https://github.com/jaquadro/OrePlus)) and in this fork's git history.

## [1.0-lakuna.1] — 2026-12-03

Unofficial port of [jaquadro/OrePlus](https://github.com/jaquadro/OrePlus) to Paper 1.21.1 / Java 21. License: MIT (unchanged from the original).

### Port changes
- Maven build added; Paper API 1.21.1; Java 21.
- The legacy numeric block-ID model was rewritten to the Material enum; renamed 1.18+ biome names are mapped and the default config updated.
- Fixed two original design issues that could stall or stop the server during chunk generation (synchronous neighbour-chunk loading, and physics-enabled setType).

### Verification
- Built successfully and verified running on a Paper 1.21.1 test server (survival2).
