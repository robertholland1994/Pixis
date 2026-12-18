# Pixis TODO
- [x] Implement the PBM P1 decoder.
- [ ] Extract shared Netpbm parsing functionality into a `NetpbmReader` class, including `next()`, `nextInt()`, `readSample()` and `readAsciiBit()`
- [ ] Expand `throwInvalidHeader()` to accept the invalid header field (width, height or MaxVal) and provide more specific error messages.
- [ ] Implement a shared `decodeImage(format)` method to replace `decodeP3()` and `decodeP6()`.
- [ ] Implement a shared method to check for unexpected EOF and throw the appropriate exception.
- [ ] Introduce try-with-resources to ensure streams are closed correctly.
- [ ] Strengthen header validation.
- [ ] Investigate empty file handling.
- [ ] Remove redundant format validation from `getRGB()`.
- [ ] Improve handling of the boundary between the P6 header and raster.
- [ ] Implement support for multiple images within a single P6 file.
- [ ] Replace hardcoded ASCII values with character literals where appropriate.
- [ ] Implement CLI argument parsing to support options in addition to the image path.
- [ ] Implement the remaining Netpbm formats (PBM P1/P4, PGM P2/P5 and PAM P7).

## Under Investigation

- [ ] Investigate BT.709 transfer-function handling for Netpbm images, including conversion to sRGB for display and whether this should be configurable through a CLI option.