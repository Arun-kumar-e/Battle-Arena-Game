# Battle Arena Game

A turn-based combat game built in Java where different character classes battle against each other using unique skills and abilities.

## 🎮 Game Overview

Battle Arena Game is a simple yet engaging combat simulation featuring:
- **Warrior** class with manual attack selection
- **Mage** class with random attack patterns
- Turn-based combat system
- Skill-based damage mechanics
- Resource management (stamina/mana)

## 🏗️ Current Architecture

### Core Classes

- **`Character`** (Abstract base class)
  - Basic attributes: name, health, cost
  - Core methods: attack(), takeDamage(), isAlive()

- **`Skills`**
  - Skill properties: name, power, cost
  - Used by character classes for special attacks

- **`Warrior`** (Character subclass)
  - Manual attack selection via user input
  - Skills: Heavy Attack (30 power, 15 cost), Slash (20 power, 5 cost)

- **`Mage`** (Character subclass)
  - Random attack selection
  - Skills: Fire Ball (30 power, 15 cost), Ice Arrow (20 power, 8 cost)

- **`Main`**
  - Game loop implementation
  - Character initialization
  - Round-by-round combat simulation

## 🚀 How to Run

1. Clone the repository:
```bash
git clone <repository-url>
cd Battle Arena Game
```

2. Compile and run:
```bash
javac src/Main.java
java -cp src Main
```

3. Follow the on-screen prompts to select Warrior attacks during combat.

## 🎯 Gameplay

- The game simulates a battle between a Warrior and a Mage
- Each round consists of both characters attacking (if alive)
- Warrior attacks are chosen manually by the player
- Mage attacks are selected randomly
- Battle continues until one character's health reaches 0
- The remaining character is declared the winner

## 🔮 Future Development Roadmap

### New Features Planned:
- **Additional Character Classes**
  - Archer with ranged attacks
  - Healer with support abilities
  - Rogue with stealth mechanics

- **Enhanced Combat System**
  - Critical hit chances
  - Status effects (poison, stun, etc.)
  - Buff/debuff system
  - Combo attacks

- **Improved UI/UX**
  - Graphical interface
  - Character animations
  - Sound effects
  - Health bars and visual feedback

- **Game Modes**
  - Player vs Player
  - Tournament mode
  - Survival mode
  - Character customization

### Code Improvements:
- **Clean Code Refactoring**
  - Separate concerns into dedicated packages
  - Implement proper design patterns (Strategy, Factory)
  - Add comprehensive error handling
  - Improve method naming and documentation

- **Architecture Enhancements**
  - Dependency injection
  - Interface-based design
  - Unit testing framework
  - Configuration management

- **Performance Optimizations**
  - Resource pooling
  - Efficient data structures
  - Memory management

## 🛠️ Technical Stack

- **Language**: Java
- **Build Tool**: Manual compilation (can be enhanced with Maven/Gradle)
- **IDE**: IntelliJ IDEA (compatible with Eclipse, VS Code)

## 📁 Project Structure

```
Battle Arena Game/
├── src/
│   └── Main.java          # Main game logic and all classes
├── .gitignore             # Git ignore file
├── README.md              # This file
└── Battle Arena Game.iml  # IntelliJ IDEA project file
```

## 🤝 Contributing

This project is actively being developed with new features and code improvements. Contributions are welcome for:

- Adding new character classes
- Implementing new skills and abilities
- Code refactoring and cleanup
- Bug fixes and optimizations
- Documentation improvements

## 📝 Notes

- Current implementation uses a single file for simplicity
- Future versions will be refactored into proper package structure
- Game balance and mechanics are subject to change
- This is a learning project focused on OOP principles and game development concepts

---

**Last Updated**: March 2026  
**Status**: Active Development ✨
