SOS Game

Overview
The SOS Game is a two-player game where players take turns placing either the letter S or O on a grid.
The objective is to form the sequence "SOS" horizontally, vertically, or diagonally.
This project enhances the basic SOS game with:
•	Both Simple and General game modes.
•	The ability to play against a computer opponent with basic strategy.

Game Modes
•	Simple Mode: The first player to create an SOS wins the game immediately.
•	General Mode: The game continues until the board is full.
-	The player with the most SOS sequences wins.
-	If both players have the same number, the game ends in a draw.

Features
•	Play as Human or Computer for both red and blue players.
•	Automatic computer opponent with:
o	Logical strategies (winning/blocking moves).
o	Random play for variety/difficulty levels.
•	Computer vs. Computer mode available for demonstrations.
•	Dynamic board size selection.
•	Displays the current player’s turn.
•	Ends with a winner announcement or draw when the board is full.
•	Includes unit tests for computer opponent functionality.

How to Play
1.	Select the game mode (Simple or General).
2.	Choose player types for Red and Blue (Human or Computer).
3.	Set the board size before starting.
4.	Players take turns placing either S or O in empty cells.
5.	The game checks for "SOS" sequences automatically and updates scores.
6.	The game ends according to the chosen mode’s rules.

Deliverables
•	User stories and acceptance criteria for computer opponent functionality.
•	Source code summary (production vs. test code).
•	Class diagram explaining the design and handling of computer players.

Class Design
The game is built with an object-oriented class hierarchy:
•	Game → Manages turns, board, and players.
•	Board → Represents the grid and updates cell contents.
•	Player (abstract) → Base class for HumanPlayer and ComputerPlayer.
•	HumanPlayer → Allows user interaction for moves.
•	ComputerPlayer → Implements automated strategies to play the game.

This design allows:
•	Flexible handling of human and computer players.
•	Support for different strategies/difficulty levels.
•	Easy extension for future features like advanced AI.
