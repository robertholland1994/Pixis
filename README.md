# Pixis

Pixis is an image decoder and viewer written entirely in Java, without any third-party dependencies.

My long-term goal with Pixis is to support as many image formats as possible, including modern, legacy and obscure image formats, as well as formats specific to video games and consoles.

The primary focus is correctness, followed by performance and memory efficiency.

![Pixis Image Viewer displaying an image](assets/screenshot.png)

## Development Status

Pixis is currently in alpha development (v0.1.0-alpha.2), working towards v0.1.0, which will introduce support for the Netpbm suite.

The initial implementations of PBM P1, PPM P3 and P6 are complete. Further improvements to the decoder(s) will be made during beta development.

The next format to be implemented is PBM P4.

## Supported Formats

| Format | Encoding | Status |
|---|---|---|
| PPM | P3 (ASCII) | Implemented |
| PPM | P6 (Raw) | Implemented |
| PBM | P1 (ASCII) | Implemented |

## Current Features

- PBM P1, PPM P3 and P6 image decoding and display.
- Support for ASCII and binary colour samples.
- Support for single-byte and two-byte binary colour samples.
- Big-endian sample reconstruction.
- Buffered file reading and support for header comments and whitespace.
- Header and RGB sample validation.
- Unexpected EOF detection.
- Integer overflow detection during decimal integer parsing.
- Support for MaxVal values between 1 and 65,535, with samples scaled to 8-bit RGB for display.
- Image dimensions limited to 8,192 pixels per axis.
- Image loading via a command-line file path.

## Requirements

- Java 22 or later
- No third-party dependencies

Pixis is currently being developed using Java 25.

## Running Pixis

From the root directory:

```powershell
java src/pixis/Pixis.java <image-path>
```

## Roadmap

See [ROADMAP.md](ROADMAP.md) for planned releases and image format support.

See [TODO.md](TODO.md) for planned improvements and outstanding development tasks.

## Changelog

See [CHANGELOG.md](CHANGELOG.md) for release history.
