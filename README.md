# Ninja Girl Adventure

Ninja Girl Adventure is a Java desktop game in which you jump over an approaching enemy, collect treasures, and try to keep playing as the game speeds up. The game window is drawn with Swing/AWT; JavaFX Media is used for audio playback.

## Features

- Start screen and keyboard controls
- Scrolling background and animated player and enemy
- Jumping, enemy collision, score tracking, and restart after game over
- Collectible treasures and a treasure-based level display
- Background music and a jump sound

## Requirements

- JDK 25 or later
- Apache Maven

The Java version and JavaFX dependencies are configured in `pom.xml`. Maven downloads the dependencies on the first build, so an internet connection may be needed.

## Run the game

From the project root, run:

```shell
mvn clean javafx:run
```

To compile and package the project without starting the game:

```shell
mvn clean package
```

The main class is `com.library.ninjagame.NinjaGame`. The project currently has no automated test sources.

## Controls

| Key | Action |
| --- | --- |
| `Enter` | Start the game; after game over, start a new game |
| `Space` | Jump |

Avoid colliding with the enemy. Collect treasures as they appear to increase your treasure count and level.

## Project layout

```text
.
├── pom.xml
├── README.md
└── src
    └── main
        ├── java
        │   └── com/library/ninjagame
        │       ├── NinjaGame.java
        │       ├── game.java
        │       ├── player.java
        │       ├── enemy.java
        │       └── treasure.java
        └── resources
            └── resources
                ├── animation images
                ├── background and character images
                └── audio files
```

### Main classes

- `NinjaGame` starts the application.
- `game` creates the window and handles the game loop, drawing, keyboard input, scoring, collisions, and audio.
- `player` loads and draws the running animation and stores the player's jump state.
- `enemy` loads and draws the enemy.
- `treasure` loads and draws the treasure and stores its position.

## Resources

Game assets are stored in `src/main/resources/resources/` and are loaded from the classpath. Keep the directory and filenames unchanged unless you also update the corresponding resource paths in the Java code.

The current code directly loads the player frames `Run__1.png` through `Run__10.png`, `background.jpg`, `enemy.gif`, `treasure.png`, `jump.mp3`, and `ontheway.m4a`. Other animation frames and media files are also bundled in the project; they are not currently loaded by the Java source.

## Contributing

For team changes, create a short-lived branch for your work, commit related changes with clear messages, and open a pull request against the shared default branch. Coordinate changes to `game.java` and resource paths with teammates because the main game class refers to the player, enemy, treasure, and bundled assets.

## License and asset credits

No project license or asset-attribution document was present when this README was written. Before publishing the repository publicly, confirm that you have permission to share the source code and every bundled image and audio file. Add the appropriate license and asset credits if required.
