# 2D Editor 3000

A desktop image editor built with JavaFX for viewing and applying transformation pipelines to raster images in PBM, PGM, and PPM formats.

## Overview

2D Editor 3000 is a Java desktop application developed at SUPSI (Scuola universitaria professionale della Svizzera italiana). It follows a clean frontend/backend layered architecture with dependency injection via Google Guice, and implements several classic design patterns including Command, Observer, Strategy, Chain of Responsibility, and Factory.

## Features

- **Image loading and display** — open PBM, PGM, and PPM images
- **Transformation pipeline** — compose and execute multiple image transformations in sequence
- **Save / Save As** — export processed images back to disk
- **History** — track applied operations with the ability to clear history
- **Internationalization** — runtime language switching via resource bundles
- **User preferences** — persistent application settings
- **About dialog** — project and author information

## Architecture

The project is split into two Maven modules:

```
2D-editor-3000/
└── frontend/          # JavaFX application (this module)
    src/main/java/
    └── ch/supsi/os/frontend/
        ├── Main.java                  # Entry point
        ├── MainFX.java                # JavaFX Application bootstrap
        ├── config/                    # Guice module and FXML loader
        ├── controller/                # Frontend controllers (MVC)
        ├── model/
        │   ├── api/                   # Model interfaces
        │   ├── impl/                  # Model implementations
        │   │   ├── command/           # Command pattern (open, save, execute…)
        │   │   └── domain/            # Domain objects (Image, Transformation…)
        │   └── observer/              # Observer interfaces
        └── view/
            ├── api/                   # View interfaces
            └── impl/                  # JavaFX view implementations
```

The **backend** module (declared as a Maven dependency) provides:

| Layer | Package | Responsibility |
|---|---|---|
| Application | `ch.supsi.os.backend.application` | Controllers exposed to the frontend |
| Service | `ch.supsi.os.backend.service` | Business logic and transformation execution |
| Repository | `ch.supsi.os.backend.repository` | Image I/O, preferences, translations |
| Readers | `…repository.impl.reader` | PBM / PGM / PPM readers (Chain of Responsibility) |
| Writers | `…repository.impl.writer` | PBM / PGM / PPM writers (Strategy pattern) |

## Design Patterns

| Pattern | Where |
|---|---|
| **Command** | `model/impl/command/` — encapsulates every user action |
| **Observer** | `model/observer/` — decouples models from views |
| **Strategy** | Backend writer implementations |
| **Chain of Responsibility** | Backend reader implementations |
| **Factory** | `WriterFactoryJSON`, `TransformationFactoryJSON` |
| **Dependency Injection** | Google Guice throughout both modules |

## Requirements

- Java 17
- Maven 3.6+
- The `backend` artifact (`ch.supsi.os:backend:2.0.0-SNAPSHOT`) must be installed in the local Maven repository

## Build

```bash
# Build and package (creates 2D-Editor3000-jar-with-dependencies.jar)
mvn clean package -f frontend/pom.xml
```

## Run

```bash
java -jar frontend/target/2D-Editor3000-jar-with-dependencies.jar
```

## Testing

Tests are written with JUnit 5, Mockito, and TestFX (headless via OpenJFX Monocle).

```bash
mvn test -f frontend/pom.xml
```

## Authors

- Luca Del Curto
- Pierpaolo Casati
- Mattia Christen

SUPSI — Bachelor of Science in Computer Science
