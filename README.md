# Uno Game Engine

Java-based Uno game engine with core gameplay logic, card management, and rule handling.

## Overview
This project provides a reusable engine for running Uno-style games. The engine
handles deck generation, turn flow, rule evaluation, and player management in a
modular way so different variations can be plugged in.

## Project Structure
- `src/engine/`: Core engine classes (game loop, managers, cards, actions).
- `src/variations/`: Game variants built on top of the engine.
- `src/GameDriver.java`: Entry point for running a game.

## Getting Started
### Prerequisites
- Java 8+ installed.

### Run the game
Compile and run with your preferred Java workflow. For example:
```bash
javac -d out $(find src -name "*.java")
java -cp out GameDriver
```

## Engine Concepts
### Managers
- **CardManager**: Builds and manages the deck, discard pile, and draws.
- **PlayerManager**: Tracks players, turn order, and direction.
- **RuleManager**: Validates plays and applies rule-specific behavior.
- **StateManager**: Maintains and prints game state.

### Cards and Actions
Cards live under `src/engine/cards/` and actions under `src/engine/actions/`.
Each action encapsulates behavior such as skip, reverse, draw two, and wild.

### Variations
Create new variations by extending the `engine.Game` class and composing
different behaviors (card generator, turn behavior, first-card behavior, etc.).

## Common Tasks
### Add a new card
1. Create a card class in `src/engine/cards/`.
2. Create an action in `src/engine/actions/` (if needed).
3. Update your card generator to include the new card.

### Add a new game variation
1. Create a new class in `src/variations/` that extends `engine.Game`.
2. Provide implementations for required managers/behaviors.
3. Update `GameDriver` to run the new variation (or add a new driver).

## Notes
- Console-based input/output is used by default.
- Rules can be customized via new implementations of the behavior interfaces.

## Documentation
- Source: `docs/PROJECT_DOCUMENTATION.md`
- PDF output: `docs/Uno-Game-Engine-Documentation.pdf`
- Generate PDF:
```bash
python3 tools/generate_pdf_docs.py
```

