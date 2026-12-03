# Pixis

Pixis is an image decoder and viewer written entirely in Java, without any third-party dependencies.

My long-term goal with Pixis is to support as many image formats as possible, including modern, legacy and obscure image formats, as well as formats specific to video games and consoles.

The primary focus is correctness, followed by performance and memory efficiency.

![Pixis Image Viewer displaying an image](assets/screenshot.png)

## Development Status

Pixis is currently in early development, working towards v0.1.0.

## Supported Formats

| Format | Encoding | Status |
|---|---|---|
| PPM | P3 | In development |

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

See [ROADMAP.md](ROADMAP.md) for planned releases and supported formats.