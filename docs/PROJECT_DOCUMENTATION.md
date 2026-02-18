# Uno Game Engine Documentation

## 1. Purpose
The Uno Game Engine is a Java-based framework for building and running Uno-style card games. It separates core mechanics (deck/card flow, turn sequence, rules, and state updates) from variation-specific behavior so that new rulesets can be added with minimal changes.

## 2. Repository Layout
- `src/engine/`: Core engine implementation.
- `src/engine/actions/`: Encapsulated behavior triggered by special cards.
- `src/engine/cards/`: Card hierarchy and card definitions.
- `src/engine/managers/`: Managers responsible for game subsystems.
- `src/engine/interfaces/`: Interfaces for extensibility and behavior injection.
- `src/engine/utils/`: Default behavior implementations and utility helpers.
- `src/variations/`: Concrete game modes built from engine components.
- `src/GameDriver.java`: Main entry point.

## 3. Core Engine Model
### 3.1 `Game`
`engine.Game` orchestrates the full play loop by coordinating managers and behavior strategies.

### 3.2 Managers
- **CardManager**: Handles deck creation, draw operations, and discard pile interaction.
- **PlayerManager**: Controls player order, turn transitions, and direction changes.
- **RuleManager**: Checks whether a move is legal and applies card effects.
- **StateManager**: Tracks visible game state and emits status output.

### 3.3 Entities
- **Player / PlayerList / PlayerNode**: Linked-list based player ordering.
- **Deck / DiscardPile**: Core card containers used during the game.

### 3.4 Cards and Actions
Special cards are represented by subclasses in `src/engine/cards/` and map to behavior objects in `src/engine/actions/`.
Common actions include:
- Skip
- Reverse
- Draw Two
- Wild
- Wild Draw Four

## 4. Extensibility Points
The engine uses interfaces so variations can replace default behavior without modifying core classes.

Important extension interfaces include:
- `ICardGenerator`
- `IFirstCardBehaviour`
- `ITurnBehaviour`
- `IFinishBehaviour`
- `IActionBehaviour`

Manager interfaces under `src/engine/interfaces/managers/` also allow swapping subsystem implementations.

## 5. Running the Project
### 5.1 Prerequisites
- Java 8 or newer

### 5.2 Compile and Run
```bash
javac -d out $(find src -name "*.java")
java -cp out GameDriver
```

## 6. Creating a New Variation
1. Create a new class under `src/variations/` that extends `engine.Game`.
2. Provide behavior implementations (custom generator, turn behavior, and/or finish behavior).
3. Wire the variation in `GameDriver` (or create a dedicated driver class).
4. Compile and run to validate gameplay.

## 7. Adding New Card Types
1. Add the card class under `src/engine/cards/`.
2. Add a corresponding action in `src/engine/actions/` if behavior is required.
3. Update card generation logic to include the new card.
4. Ensure rule validation recognizes the card.

## 8. Generating PDF Documentation
This repository includes `tools/generate_pdf_docs.py`.
Run:
```bash
python3 tools/generate_pdf_docs.py
```
The command generates `docs/Uno-Game-Engine-Documentation.pdf` from this markdown document.
