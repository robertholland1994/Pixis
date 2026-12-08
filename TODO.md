# Pixis TODO

- [ ] Implement the PPM P6 decoder.
- [ ] Extract shared Netpbm parsing functionality into a `NetpbmReader` class, including `next()`, `nextInt()` and `readSample()`.
- [ ] Expand `throwInvalidHeader()` to accept the invalid header field (width, height or MaxVal) and provide more specific error messages.
- [ ] Implement CLI argument parsing to support options in addition to the image path.
- [ ] Implement the remaining Netpbm formats (PBM P1/P4, PGM P2/P5 and PAM P7).

## Under Investigation

- [ ] Investigate BT.709 transfer-function handling for Netpbm images, including conversion to sRGB for display and whether this should be configurable through a CLI option.