# Ninja Girl Adventure

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.2-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red?logo=apachemaven&logoColor=white)

**Ninja Girl Adventure** is a Java desktop runner game built with Swing/AWT and JavaFX Media. Avoid incoming enemies, collect treasures, and survive as the game becomes progressively faster.

## Gameplay

- Press **Enter** to begin.
- Use **Space** to jump over enemies.
- Collect treasures that appear along the course.
- Watch the score, treasure count, level, and next target in the header.
- Avoid enemy collisions or the run will end.
- Press **Enter** after game over to restart.

## Features

- Animated ninja running frames
- Scrolling background
- Moving enemy and increasing enemy speed
- Jump physics and collision detection
- Treasure collection and level tracking
- Start, game-over, and restart screens
- Background and jump audio

## Controls

| Key | Action |
|:---|:---|
| `Enter` | Start the game or restart after game over |
| `Space` | Jump |

## Requirements

Before running the project, install:

- **JDK 25**
- **Apache Maven 3.9+** (or a compatible recent Maven release)

Java and JavaFX settings are defined in [`pom.xml`](pom.xml). Maven may need an internet connection the first time it downloads dependencies.

## Run the Game

Clone the repository and change into the project directory:

```bash
git clone https://github.com/Patali-Ihillagolla/Ninja-Game.git
cd Ninja-Game
```

Launch the application with Maven:

```bash
mvn clean javafx:run
```

The application's entry point is [`NinjaGame`](src/main/java/com/library/ninjagame/NinjaGame.java).

## Build

Compile and package the project:

```bash
mvn clean package
```

The build creates output in the `target/` directory.

## Project Structure

```text
Ninja-Game/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/library/ninjagame/
        │       ├── NinjaGame.java
        │       ├── game.java
        │       ├── player.java
        │       ├── enemy.java
        │       └── treasure.java
        └── resources/
            └── resources/
                ├── Run__1.png ... Run__10.png
                ├── background.jpg
                ├── enemy.gif
                ├── treasure.png
                ├── jump.mp3
                └── ontheway.m4a
```

## Main Components

| Component | Responsibility |
|:---|:---|
| [`NinjaGame`](src/main/java/com/library/ninjagame/NinjaGame.java) | Application entry point |
| [`game`](src/main/java/com/library/ninjagame/game.java) | Window, game loop, input, collision, scoring, and audio |
| [`player`](src/main/java/com/library/ninjagame/player.java) | Ninja animation and jump state |
| [`enemy`](src/main/java/com/library/ninjagame/enemy.java) | Enemy image and movement settings |
| [`treasure`](src/main/java/com/library/ninjagame/treasure.java) | Treasure image and position |

## Assets

Game assets are stored in [`src/main/resources/resources/`](src/main/resources/resources). They are loaded from the Java classpath, so paths and filenames must remain consistent with the resource-loading code.

The active code loads the running frames `Run__1.png` through `Run__10.png`, `background.jpg`, `enemy.gif`, `treasure.png`, `jump.mp3`, and `ontheway.m4a`. Additional animations and media are included in the resources directory but are not all used by the current implementation.

## Testing

This project currently has no automated test suite or test source directory.

