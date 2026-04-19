# Pacman Game - Project Report

## 1. Project Overview
**Project Name:** Java Pacman Arcade Game  
**Language:** Java  
**Core Technologies:** Java Swing, Java AWT (Abstract Window Toolkit)  

**Objective:**  
The goal of this project is to recreate the classic 2D arcade game **Pacman** using standard Object-Oriented Programming (OOP) principles in Java. The game is designed to be highly interactive, visually engaging, and structured in a beginner-friendly OOP architecture, making the code easy to understand, maintain, and expand.

---

## 2. Game Features
* **Interactive Gameplay:** The user controls Pacman using the keyboard arrow keys to navigate the maze.
* **Intelligent Ghosts:** Enemies (Ghosts) move around the map and bounce off walls to chase the player.
* **Score Tracking:** Collecting coins increases the player's score by 10 points each.
* **Win/Loss Conditions:** 
  * *Win:* The player successfully collects all coins on the map.
  * *Loss:* The player collides with a Ghost.
* **Dynamic Wrapping:** Moving off the edges of the screen wraps the player/ghosts seamlessly to the opposite side of the map.
* **Instant Restart:** The player can press the `R` key to instantly restart the game upon winning or losing.

---

## 3. Object-Oriented Architecture
The project heavily utilizes OOP principles (Encapsulation, Inheritance, and Polymorphism). The codebase is divided into clear, logical classes:

### `GameObject` (Base Class)
This is the foundational class representing any entity inside the game world. 
* **Properties:** Tracks coordinates (`x`, `y`), dimensions (`width`, `height`), and the visual `Image`.
* **Behavior:** Contains the `checkCollision()` method, which uses AABB (Axis-Aligned Bounding Box) logic to detect if two objects are overlapping.
* **OOP Principle:** **Encapsulation** (Variables are protected, accessible via getters/setters).

### `GameCharacter` (Child Class)
This class extends `GameObject` and is used for entities that can move around the screen (Pacman and the Ghosts).
* **Properties:** Tracks movement directions, current speed, and starting positions.
* **Behavior:** Contains complex logic like `move()`, `revertMove()`, and `modifyDirection()` which updates velocities based on the character's facing direction while actively avoiding walls.
* **OOP Principle:** **Inheritance** (inherits properties from `GameObject`).

### `Pacman` (Game Engine & UI)
This class extends `JPanel` and serves as the main game engine.
* **Map Loading:** Reads a simple String array (`tileMap`) to visually generate Walls, Coins, Pacman, and Ghosts.
* **Game Loop:** Uses a `javax.swing.Timer` running at 50 milliseconds to continuously update positions, check collisions, and repaint the screen.
* **Polymorphism:** Maintains a single `HashSet<GameObject>` to easily manage standard items and `HashSet<GameCharacter>` for moving items, treating them interchangeably when checking boundary collisions.

### `App` (Main Entry Point)
A lightweight wrapper class that initializes the `JFrame` (the game window), sets the exact window dimensions, adds the `Pacman` panel, and displays it to the user.

---

## 4. Core Mechanics

### The Tile Map System
The game level is generated dynamically from a text-based array where characters represent different entities:
* `X`: Solid Wall
* `P`: Pacman Starting Position
* ` ` (Space): Coin / Food
* `b, o, p, r`: Different colored Ghosts
* `O`: Empty space (passable but no coin)

### Collision Detection
Collisions are calculated by comparing the rectangular boundaries of two objects. Before a `GameCharacter` makes a definitive turn, the game temporarily moves the character forward, checks if it intersects with a `Wall`, and if so, reverts the move—preventing characters from walking through solid objects.

---

## 5. Conclusion
This project successfully demonstrates how complex game logic can be simplified using Object-Oriented Programming. By separating static logic (`GameObject`) from movement logic (`GameCharacter`) and game loop rendering (`Pacman`), the project becomes highly scalable. Future features—such as power-ups, scoreboards, or new enemy types—can now be added with minimal effort.
