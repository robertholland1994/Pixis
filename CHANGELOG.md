# Changelog

All notable changes to Pixis will be documented in this file.

## [Unreleased]

## [0.1.0-alpha.3] - 2026-12-18

### Added

- Initial implementation of the PBM P1 decoder.
- Support for reading ASCII bitmap samples.
- PBM raster sample validation.
- Five PBM P1 sample images.
- ImageLoader class for selecting decoders based on file extensions.

### Changed

- Separated image loading from ImageViewer.
- Updated PPMDecoder.decode() to return a BufferedImage.
- Improved file path and extension validation.
- Moved command-line argument validation into Pixis.

## [0.1.0-alpha.2] - 2026-12-12

### Added

- Initial implementation of the PPM P6 decoder.
- Support for single-byte and two-byte binary colour samples.
- Big-endian colour sample reconstruction.
- Unexpected EOF detection when reading binary colour samples.
- PPM P6 sample images with varying MaxVal values.

### Changed

- Updated `getRGB()` to support both ASCII and binary colour sample reading.
- Reorganised methods within `PPMDecoder` based on their responsibilities.

## [0.1.0-alpha.1] - 2026-12-08

### Added

- Initial implementation of the PPM P3 decoder.
- Buffered input stream reading.
- Support for whitespace and comments within PPM files.
- Image header validation.
- RGB sample validation.
- Integer overflow detection during decimal integer parsing.
- Support for MaxVal values between 1 and 65,535.
- RGB sample scaling to 8-bit colour values.
- Maximum image dimension restriction of 8,192 pixels per axis.
- Swing-based image viewer.
- Image loading via a command-line file path.
- Pixis application icon.
