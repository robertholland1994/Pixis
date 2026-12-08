# Pixis Roadmap

The long-term goal of Pixis is to support as many image formats as possible, with all decoders being implemented entirely in Java.

The following roadmap outlines what I currently plan to implement. This will likely change as development progresses.

## v0.1.0 — Netpbm

The first release will focus on implementing the entire Netpbm family of image formats.

- [ ] P1 — PBM (ASCII)
- [ ] P2 — PGM (ASCII)
- [x] P3 — PPM (ASCII)
- [ ] P4 — PBM (Binary)
- [ ] P5 — PGM (Binary)
- [ ] P6 — PPM (Binary)
- [ ] P7 — PAM

All seven formats will be supported before releasing v0.1.0.

## v0.2.0 — Additional Formats

I plan to implement a further five to seven image formats, including:

- [ ] MTV
- [ ] Nintendo 64 IA16

I also plan to look at BT.709 colour conversion.

## v0.3.0 — TBD

## v0.4.0 — TBD

## v0.5.0 — Game Image Formats

This release will focus on image formats used by video games and consoles.

The exact formats are yet to be decided.

## v1.0.0 — First Stable Release

My goal is to have implemented at least 191 of the original 381 entries in the image format catalogue before releasing v1.0.0.

Prior to this release, I also plan to:

- Introduce automated testing.
- Improve decoding performance.
- Reduce unnecessary memory allocations.
- Improve error handling.
- Expand command-line functionality.
- Refactor shared decoding functionality.

## v1.1.0 — Image Editing

Following the first stable release, I plan to begin introducing image editing functionality whilst continuing to implement additional image formats.

## Long-Term Goals

- Support as many image formats as possible.
- Continue to support obscure, legacy and game-specific formats.
- Maintain a Java-only codebase without third-party dependencies.
- Continually improve decoding performance and memory efficiency.
