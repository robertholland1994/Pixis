# Changelog

All notable changes to Pixis will be documented in this file.

## [Unreleased]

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