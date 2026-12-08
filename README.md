# Pixis

Pixis is an image decoder and viewer written entirely in Java, without any third-party dependencies.

My long-term goal with Pixis is to support as many image formats as possible, including modern, legacy and obscure image formats, as well as formats specific to video games and consoles.

The primary focus is correctness, followed by performance and memory efficiency.

![Pixis Image Viewer displaying an image](assets/screenshot.png)

## Development Status

Pixis is currently in alpha development, working towards v0.1.0, which will introduce support for the Netpbm suite.

The initial implementation of PPM P3 is complete. Further improvements to the P3 decoder will be made during beta development.

The next format to be implemented is PPM P6.

## Supported Formats

| Format | Encoding | Status |
|---|---|---|
| PPM | P3 (Plain) | Implemented |

## Current Features

- PPM P3 image decoding and display.
- Buffered file reading and support for comments and whitespace.
- Header and RGB sample validation.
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