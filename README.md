# TankTroubleLite

A two-player Java tank game inspired by Tank Trouble.

> **Status: Playable, still being polished.** Two players can play full rounds on one keyboard. We are continuing to add maze layouts and extra gameplay features.

## Current Features

- **Maze system:** grid-based mazes with walls and boundary checking
- **Preset layouts:** small, open, and corridor mazes via `MazeFactory`, with a random layout chosen each round
- **Tank movement:** tanks move through the maze and are blocked by walls and edges
- **Swappable movement behavior:** movement is controlled by strategy classes (basic left, basic right, and keyboard control)
- **Player-controlled movement:** each player steers their own tank using the keyboard
- **Shooting and bullets:** tanks fire bullets that travel in a straight line and bounce off walls and maze edges
- **Collision and hit detection:** a bullet hitting a tank ends the round; both tanks hit at once is a draw
- **Two-player gameplay with scoring:** the winner of each round scores a point on the scoreboard
- **Graphical display:** the maze, tanks, bullets, and scores are drawn with Java 2D using simple shapes

## Planned Features

- [ ] More maze layouts
- [ ] Diagonal bullet bounces
- [ ] Tanks blocking each other
- [ ] First-to-N-wins match
- [ ] Computer-controlled tank (using a new movement strategy)

## Project Structure

```
tanktroublelite/
├── Main.java   Entry point; creates and connects everything
├── maze/       Maze, MazeBuilder, MazeFactory, Direction, MazeProvider, RandomMazeProvider
├── strategy/   MovementStrategy and its implementations, DirectionalInput
├── tank/       Tank
├── game/       Game, Player, Bullet, Scoreboard, GameSettings, SpawnPolicy, game states, GameEventListener
├── input/      InputHandler and the Command classes
└── ui/         GamePanel (Java 2D drawing)
```

## Design Patterns Used

- **Builder** (`MazeBuilder`): Constructs mazes by adding walls step by step. Since we are familiar with a maze builder, we thought incorporating a maze builder for our game would suit it perfectly since we learned the pattern in class and throughout our polymorphia homeworks. This pattern also makes it easier to create different maze layouts as we continue working on the project.

- **Factory** (`MazeFactory`): Provides ready-made maze layouts. As we continue working on it, we will add more maze layouts for players to choose from when playing the game. This separates the creation of specific maze layouts from the rest of the game.

- **Strategy** (`MovementStrategy`): Lets tanks use different movement behaviors. We use it for the player who uses the WASD keys and the player who uses the arrow keys, which both use `KeyboardMovementStrategy`. With the common interface for the tank's movement behavior, the tank's movement logic stays separate from the specific behavior used, and we could later add a computer-controlled tank without changing `Tank`.

- **Observer** (`GameEventListener`): The `Game` announces when a round starts and ends, and the `Scoreboard` and `GamePanel` register to react to those events. This lets the game logic stay separate from the scorekeeping and the display, since the game does not need to know who is listening.

- **Command** (`Command`, `StartMoveCommand`, `StopMoveCommand`, `FireCommand`): Each key is mapped to a command object by `InputHandler`. This avoids a long chain of if/else statements for key handling and makes it easy to change which keys control which action.

- **State** (`GameState`, `PlayingState`, `RoundOverState`): The game behaves differently while a round is being played and during the short pause after a round ends. Each state handles its own behavior, so the game loop does not need flags and if/else checks.

## Other Design Notes

- **Dependency injection:** `Game` receives its maze provider, spawn policy, players, and settings through its constructor, and `Main` is the only class that creates the concrete objects and connects them.
- **Coding to abstractions:** interfaces such as `MazeProvider`, `SpawnPolicy`, `MovementStrategy`, and `GameEventListener` keep the classes loosely coupled.
- **Polymorphism instead of branching:** `Direction` carries its own x/y offsets, so no switch statements are needed to work out where a tank or bullet is heading.
- **Grid-based movement:** tanks and bullets move one cell at a time, and bullets move faster than tanks.

## Getting Started

Requires Java 11 or newer.

```bash
./gradlew run        # macOS / Linux
gradlew.bat run      # Windows
```

Run the unit tests with:

```bash
./gradlew test
```

## Controls

| | Move | Fire |
|---|---|---|
| **Red** | W A S D | Q |
| **Blue** | Arrow keys | Space |

Each player can have up to 3 bullets in flight at once, and bullets disappear after a couple of seconds. Bullets bounce off walls, so watch out for your own shots.

## Authors

- Amir Mhamdi
- Alan Ayala
