**Overview**

This project is a fully playable implementation of the 2048 game built in Java using the Processing library for graphics, animation, and input handling. The game supports smooth, frame-based tile movement, keyboard controls, random tile generation, timing and restart functionality, configurable board sizes via command-line arguments, and an additional click-to-spawn feature for interaction and testing. The project was structured using Gradle and follows clear object-oriented design, separating game logic, rendering, and cell state management.

**Features**

- Classic 2048 gameplay mechanics (sliding and merging tiles)

- Smooth, frame-based tile movement and animation

- Keyboard controls using arrow keys

- Random tile spawning (2 or 4) after valid moves

- Game timer and restart functionality

- Variable board size configurable via command-line arguments

- Click-to-spawn tiles for testing and experimentation

- Modular OOP design with reusable components

**Controls**

Arrow Keys – Move tiles (Up, Down, Left, Right)

R – Restart the game

Left Mouse Click – Spawn a random tile (2 or 4) in an empty cell

**Running the Game**

*Using Gradle*

If Gradle is configured in the project:

./gradlew run


To run with a custom board size (e.g. 5×5):

./gradlew run --args="5"

*Using an IDE*

Run the main method in App.java.

You may optionally provide a single command-line argument to specify the board size:

Example: 4 (default), 5, 6

Project Structure
- App.java        # Main game loop, input handling, movement, animation, and game state
- Cell.java       # Cell representation, tile values, and rendering logic
- build.gradle    # Gradle build configuration

**Technologies Used**

- Java

- Processing (PApplet)

- Gradle

- Git

- Visual Studio Code

**Design Notes**

- The game logic separates movement, merging, and rendering for clarity and maintainability.

- Tile animation is implemented using frame-based updates within Processing’s draw loop.

- Board size scaling automatically adjusts the window dimensions and cell layout.

**Future Improvements**

- Full merge-animation smoothing

- Score tracking and high-score persistence

- Dedicated game-over screen

- Touch/mobile input support

