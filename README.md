A console-based two-player chess game featuring only pawns, written in Kotlin. Two players take turns moving their pawns across an 8×8 board, aiming either to reach the opposite edge or capture all of the opponent's pieces.

## Features
* **Two-Player Mode:** Turn-based gameplay for White (`W`) and Black (`B`) players with custom player names.
* **ASCII Board Visualization:** Clear 8×8 grid with standard algebraic coordinates (`a1`–`h8`).
* **Full Move Validation:**
  * Single-step forward movement and two-step opening move from starting positions (`2nd` and `7th` ranks).
  * Diagonal pawn captures (left and right).
  * Prevention of jumping over blocking pawns or moving onto occupied squares.
  * Input coordinate validation (`[a-h][1-8][a-h][1-8]`) and piece ownership checks.
* **Game End Detection:** Automatically detects win conditions (reaching the opposite rank or capturing all enemy pawns) and stalemate states.

## Example Gameplay
```text
Pawns-Only Chess
First Player's name:
Alice
Second Player's name:
Bob
  +---+---+---+---+---+---+---+---+
8 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
7 | B | B | B | B | B | B | B | B |
  +---+---+---+---+---+---+---+---+
6 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
5 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
4 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
3 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
2 | W | W | W | W | W | W | W | W |
  +---+---+---+---+---+---+---+---+
1 |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
    a   b   c   d   e   f   g   h  
Alice's turn:
e2e4
```

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Open the project in **IntelliJ IDEA** (or any Kotlin-compatible IDE).
3. Run the `main()` function in `src/main/kotlin/Main.kt`.
4. Enter moves in the format `<start><end>` (e.g., `e2e4` to move, `d4e5` to capture), or type `exit` to quit the game.

## Project Structure
* `Game` — handles player registration and starts the match.
* `GameController` — manages game turns, input validation, movement rules, captures, and win/stalemate checks.
* `Board` — stores the 8×8 grid state and renders the board in the console.
* `Player` & `PawnColor` — represent player data and piece colors.
