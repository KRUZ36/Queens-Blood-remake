# Code Overview

Overview:
- The project is a turn based strategy card game that is implemented in java using the Model, View, Controller pattern.
  - It models a full game system with players, decks, cards and gameplay rules.
  - It is aimed to be designed to support human and AI players in the future, by creating and implementing a UserPlayer 
    interface.
- **checkstyle file does not work when imported**

Key Components:
  - Model
    - Represents the state and the rules of the game itself. It manages players, decks, cards and turn order
    - It drives the gameplay logic, it enforces valid moves and updates game state after each action
  - View
    - This is responsible for displaying the game’s state to the user. In this assignment it is shown through text.
    - The view is driven by the model, it observes changes and updates the text representation accordingly.
  - Controller
    - There is no controller to be made in this assignment currently

Key subcomponents:
  - In the model
  - SanguineImplementation
    - This is the main class that manages gameplay logic, including turn order and move validation
  - UserPlayer
    - Interface to help with implementation of AI users in the future. 
  - Card, Deck, Hand
    - Represents the core game elements used by players to perform actions
  - Within the view
    - SanguineTextualView
      - Displays the board after each turn through text.

---
# AI_Implementation explination.

The player class holds shared behavior between human Players and AI Players, this is the Parent Class for an AIPlayer.
AIPlayer should implement a player and replace the parts of humans with code. When constructing it should do everything
the Player does like be assigned a deck, however everything in Player class, which requires human interference should
be coded in with the only thing requiring changing by a human being the level of difficulty for the AI. Using a while
loop in a game like this or a game with a boolean flag that runs until the game is over, and runs something like
chooseMove() is a great way to implement this letting players run their turn and then moving on to an AI and then
automatically flowing the game which can be a problem with a proper AI opposed to this type of game intelligence.
This structure is also good for making other types of players in the design, for example an online player or maybe
a local player with more cards for special game modes.

