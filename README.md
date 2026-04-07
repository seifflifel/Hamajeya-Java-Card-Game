# Hamajeya - Card Game in Java

An object-oriented Java project based on a fast-paced card game focused on reflexes and strategy.

This project puts into practice the concepts of classes, interfaces, inheritance, and card-pile management in a console version. It is inspired by a game where players must place a card whose value is adjacent to the card in the center.

## Overview

The game pits 2 players against each other. Each player receives 3 piles of 4 cards, for a total of 12 cards. Only the first card of each pile is visible at the beginning of the game.

A card is placed at the center of the table and acts as the reference card. Players can play a card if its value is 1 higher or 1 lower than the center card. Ace and King are considered adjacent.

This project is inspired by a real fast-paced card game that is fun to play with friends and family. The game can naturally expand to many players, creating an exciting and chaotic experience. However, for this Java implementation, we have limited it to 2 players to keep the logic manageable and avoid excessive complexity in the console version.

The current version of the project is played in the console. The program displays the visible cards and asks the user to choose a card to play from the available piles.

## Screenshot

![Game screenshot](assets/Game_example.png)

## Features

- **Real-time card validation**: Instantly check if a card can be played based on rank adjacency.
- **Shuffled deck**: Cards are randomly shuffled to ensure unpredictability in each game.
- **Visible card piles**: Both players can see the top card of each opponent's pile, adding a strategic layer.
- **ASCII card rendering**: Beautiful ASCII representation of each card with suits and ranks.
- **Turn-based console interface**: Easy-to-use text-based input for card selection.
- **Object-oriented design**: Demonstrates proper use of classes, interfaces, and inheritance.

## Game Rules

1. A standard 52-card deck is created and shuffled.
2. Each player receives 3 piles of 4 cards.
3. The first card from the deck is placed in the center of the table.
4. A player can play a card if its value is 1 higher or 1 lower than the center card.
5. When a card is played, the next card in the same pile becomes visible.
6. If no player can play, a new card is drawn from the deck and placed in the center.
7. The first player to empty all their piles wins.
8. If the deck is empty and no move is possible, the game ends in a draw.

## How to Play

1. **Start the game**: Run the program and it will automatically initialize a new game with 2 players.
2. **Observe the table**: The center card is displayed. This is the card you must match.
3. **Choose a pile**: Enter a number to select which pile you want to play from:
   - **1, 2, or 3** for Player 1's piles
   - **7, 8, or 9** for Player 2's piles
4. **Validate your move**: The game checks if the top card of your chosen pile is valid (1 rank higher or lower than the center card).
5. **Next card revealed**: If your move is valid, the next card in that pile becomes visible for future turns.
6. **Continue**: Keep playing until one player empties all their piles (winner) or the deck runs out.

## Project Structure

```text
src/
  module-info.java
  JeuCartes/
    Carte.java
    Jouable.java
    Joueur.java
    Paquet.java
    PaquetAbstrait.java
    jeu.java
```

## Main Classes

- `Carte`: represents a card with a rank and a suit.
- `Jouable`: interface that defines the validity rule for a card.
- `PaquetAbstrait`: abstract class that defines the basic operations for a card pile.
- `Paquet`: concrete implementation of a card pile.
- `Joueur`: manages the 3 piles assigned to a player.
- `jeu`: program entry point and main game loop.

## How It Works

When the program starts, it:

1. creates a full 52-card deck,
2. shuffles it,
3. deals 3 piles to each player,
4. places one card in the center,
5. displays the visible cards,
6. asks the player to choose a pile to play.

## Running the Project

The project can be run from a Java IDE such as Eclipse or IntelliJ.

### From an IDE

1. Import the Java project.
2. Make sure the source module is `src`.
3. Run the `JeuCartes.jeu` class.

### From the Command Line

```bash
javac -d out src/module-info.java src/JeuCartes/*.java
java -p out -m Hamajeya1/JeuCartes.jeu
```

## Example Console Output

```text
== Nouveau tour ==
Carte sur la table:
+---------+
| 5       |
|         |
|    ♦    |
|         |
|       5 |
+---------+

Joueur 1:                                        Joueur 2:
+---------+   +---------+   +---------+    ||    +---------+   +---------+   +---------+
| 7       |   | Q       |   | 4       |    ||    | 2       |   | K       |   | A       |
|         |   |         |   |         |    ||    |         |   |         |   |         |
|    ♣    |   |    ♥    |   |    ♠    |    ||    |    ♦    |   |    ♥    |   |    ♠    |
|         |   |         |   |         |    ||    |         |   |         |   |         |
|       7 |   |       Q |   |       4 |    ||    |       2 |   |       K |   |       A |
+---------+   +---------+   +---------+    ||    +---------+   +---------+   +---------+

Choisissez une carte ?  jouer (1, 2, 3 pour Joueur 1 ou 7, 8, 9 pour Joueur 2):
```

## Authors

Seif Flifel & Salma Hazgui

**Project Date**: December 2024
**Project Context**: POO project for IIA2 at INSAT