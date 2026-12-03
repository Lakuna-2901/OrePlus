OrePlus
=======

OrePlus is a Bukkit server plugin that modifies the amount of ore generated in the world when new chunks are created, without changing the underlying style of generation.  OrePlus uses the same algorithm for generating deposits as vanilla Minecraft, and can be used to create additional deposits of an ore at different depths or of different sizes.  It can also be used to create deposits of non-ore blocks.  For tighter control, there are configuration options to further restrict where the ore generator is applied, and to optionally clear an area of existing ore blocks before applying new deposits.

---

## Revival port — Paper 1.21.1

This repository is an unofficial revival fork of [jaquadro/OrePlus](https://github.com/jaquadro/OrePlus). The original project is no longer maintained for current servers, so it has been ported to **Paper 1.21.1** (Java 21). All credit for the original plugin goes to its original author(s). The original license and copyright notices are preserved unchanged — see `LICENSE.txt` in this repository (license: MIT).

Current port version: **1.0-lakuna.1** — see [CHANGELOG.md](CHANGELOG.md) for the port's change history.

What changed in the port:
- Maven build added; Paper API 1.21.1; Java 21.
- The legacy numeric block-ID model was rewritten to the Material enum; renamed 1.18+ biome names are mapped and the default config updated.
- Fixed two original design issues that could stall or stop the server during chunk generation (synchronous neighbour-chunk loading, and physics-enabled setType).
