# Resource & Factory Game — Object-Oriented Programming project in Java

Team project for the **Object-Oriented Programming** course, Bachelor's in Computer Science (L2), Université Paris Cité, 2024–2025.

This 2D tile-based game is about resource management and automation. The player explores a map, harvests resources, sets up harvesters and factories to automate production, trades at a market and crafts items.

## Features

- **Movement**: use the arrow keys, or click a cell to walk there automatically with pathfinding.
- **Harvesting**: collect resources such as wood and iron by clicking on them.
- **Automation**: place harvesters and factories that keep producing over time.
- **Market**: buy and sell resources.
- **Inventory and crafting**: manage resources and craft weapons and items. Crafting takes time, depending on the complexity of the item.
- **Save and load** the game.

## Technical highlights

- **Java with Swing** for the user interface.
- **MVC architecture**: `GameModel`, `GameView` and `GameController`.
- **Object-oriented design**:
  - a `Machine` hierarchy for harvesters and factories, with one panel per entity type;
  - a `world` package for the map, cells and pathfinding;
  - an `entities` package for the player, the inventory and the market.
- **Unit tests** in `tests/` for the model, the player and resources.
- A project report is included: `Rapport_ProjetPOO.pdf`.

## Run

The entry point is `src/main/Game.java`. Open the project in a Java IDE, such as IntelliJ IDEA or VS Code, and run the `Game` class.

## Controls

- **Arrow keys** or **mouse click**: move.
- **Click a resource**: harvest it.
- **`i`**: open the inventory (resources, placing machines, crafting).
- **Click the market**: buy or sell.

## Team

Team project. Original repository hosted on the university's GitLab.
