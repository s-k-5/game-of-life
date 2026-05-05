# Conway's Game of Life

A Java implementation of Conway's Game of Life.

---

## What It Does

Simulates Conway's Game of Life on a 25x25 grid.
Starts with the **Glider** pattern placed at the center and evolves it for 40 generations,
printing the grid state to the console after each tick.

---

## How To Run

**Requirements:** Java 11 or higher

```bash
# Compile
javac -d out src/gameoflife/*.java src/gameoflife/**/*.java

# Run
java -cp out GameOfLife
```

**Expected output:**
```
=======================================================
Game Of Life starting ......
PATTERN: GLIDER
GRID: 25X25 | GENERATIONS: 40
=======================================================

GENERATION: 0 | ALIVE: 5
 . . . . . . . . . . . . # . . .
 . . . . . . . . . . . . . # . .
 . . . . . . . . . . . # # # . .
...
```

The Glider moves diagonally across the grid, repeating its shape every 4 generations.

---

## Project Structure

```
src/
└── gameoflife/
    ├── GameOfLife.java          → Entry point. Wires all components together.
    ├── config/
    │   └── GameConfig.java      → Grid size, generation count, delay. All config in one place.
    ├── model/
    │   └── Grid.java            → 25x25 boolean grid. Stores cell states, counts neighbors.
    ├── rule/
    │   ├── EvolutionRule.java   → Interface for any rule set.
    │   └── DefaultEvolutionRule.java → Conway's 4 rules.
    ├── engine/
    │   └── EvolutionEngine.java → Applies rules each tick. Returns new grid. Does not mutate input.
    ├── pattern/
    │   ├── Pattern.java         → Interface for any starting pattern.
    │   └── GliderPattern.java   → Places the 5-cell Glider at a given center position.
    ├── renderer/
    │   ├── GridRenderer.java    → Interface for any output format.
    │   └── ConsoleRenderer.java → Prints grid to console with generation number and alive count.
    └── runner/
        └── GameRunner.java      → Orchestrates the game loop: seed → render → tick → repeat.
```

---

## Design Decisions

**Separation of concerns** — each class has one job:
- `Grid` stores state and counts neighbors. Does not apply rules.
- `EvolutionEngine` applies rules. Does not render or store state.
- `ConsoleRenderer` prints output. Does not know rules or patterns.
- `GameRunner` orchestrates. Does not know how any component works internally.

**Interfaces for extensibility:**
- Add a new pattern → implement `Pattern`. Zero other changes.
- Change output format → implement `GridRenderer`. Zero other changes.
- Change rules → implement `EvolutionRule`. Zero other changes.

**Simultaneous update:**
Each tick reads from the current grid and writes to a copy.
A cell dying this tick does not affect its neighbor's count in the same tick.
This is required by the Game of Life specification.

**Immutable grid dimensions:**
`Grid.rowCount` and `Grid.columnCount` are `final` — dimensions never change after construction.

---

## The 4 Conway Rules (Implemented in `DefaultEvolutionRule`)

| Rule            | Condition                               | Result   |
|-----------------|-----------------------------------------|----------|
| Underpopulation | Live cell + fewer than 2 live neighbors | Dies     |
| Survival        | Live cell + 2 or 3 live neighbors       | Survives |
| Overcrowding    | Live cell + more than 3 live neighbors  | Dies     |
| Reproduction    | Dead cell + exactly 3 live neighbors    | Born     |

---

## Configuration

All settings are in `GameConfig.defaultConfig()`:

| Setting     | Value   | Description                            |
|-------------|---------|----------------------------------------|
| Grid size   | 25 x 25 | As per assignment                      |
| Generations | 40      | Number of ticks to run                 |
| Delay       | 200ms   | Pause between generations              |
| Pattern     | Glider  | Placed at grid center (row 12, col 12) |

---

## Assumptions Made

- Grid is bounded (25x25). Cells at the edge treat out-of-bounds neighbors as dead. No wrap-around.
- Delay is 200ms between generations so the Glider movement is visible in the console output.
- Generation 0 is the initial seed state (printed before the first tick).