package org.example

class GameController(
    private val board: Board,
    private val players: List<Player>,
) {
    private var currentPlayerIndex = 0
    private val chessBoard = board.chessBoard
    private var startPositionList = listOf(
        "a2", "b2", "c2", "d2", "e2", "f2", "g2",
        "h2", "a7", "b7", "c7", "d7", "e7", "f7", "g7", "h7", "60", "61", "62",
        "63", "64", "65", "66", "67", "10", "11", "12", "13", "14", "15", "16", "17"
    )
    private val meaningsTranslation = mapOf(
        'a' to 0, 'b' to 1, 'c' to 2, 'd' to 3, 'e' to 4, 'f' to 5, 'g' to 6, 'h' to 7,
        '1' to 7, '2' to 6, '3' to 5, '4' to 4, '5' to 3, '6' to 2, '7' to 1, '8' to 0
    )

    fun startGame() { // печатем доску
        while (true) {
            board.printBoard()
            val currentPlayer = players[currentPlayerIndex]
            println("${currentPlayer.name}'s turn:")// попеременно вызываем игроков
            var input = readln()
            if (input == "exit") break// проверяем не хочет ли игрок завершить игру
            input = correctMove(input)//проверяем корректность хода
            if (input == "exit") break

            input = move(input)
            if (input == "exit") break

            currentPlayerIndex = 1 - currentPlayerIndex
        }
    }


    private fun correctMove(input:String): String {
        val player = players[currentPlayerIndex]
        var currentInput = regexExamination(input) //проверка введенных значений на правильное расположение букв и цифр
        if (currentInput == "exit") return "exit"
        while (true) {
            // Проверка начальных условий и правильности хода с учетом логики игры
            val startPos = currentInput.substring(0, 2)
            val endPos = currentInput.substring(2, 4)
            val startRow = startPos[1]
            val endRow = endPos[1]
            //длина хода в зависимости какой игрок ходит
            val strokeLength = if (player.suit == PawnColor.WHITE) endRow - startRow else startRow - endRow
            //проверяем стартовая ли это позиция если да то мы можем сделать шаг 1 или 2
            when {
                checkingCapture(currentInput) -> break// проверяем не хочет ли игрок сделать захват и на правильную ли клетку он собирается это сделать

                currentInput[0] == currentInput[2] && startPositionList.contains(startPos) && strokeLength in 1..2 -> break
                currentInput[0] == currentInput[2] && strokeLength == 1 -> break
                else -> {
                    currentInput = invalid()
                    if (currentInput == "exit") return "exit"
                    currentInput = regexExamination(currentInput)
                    if (currentInput == "exit") return "exit"
                }
            }
        }
        return currentInput
    }

    private fun regexExamination(input:String): String {
        val regex = "[a-h][1-8][a-h][1-8]".toRegex()  // правильный диапазон
        var currentInput = input
        while (currentInput != "exit" && (!regex.matches(currentInput) || currentInput.substring(
                0,
                2
            ) == currentInput.substring(2, 4))
        ) {
            currentInput = invalid()//invalid
        }
        return currentInput
    }

    private fun checkingCapture(input:String): Boolean = if (input[0] != input[2]) captureCapability(input) else false
    private fun captureCapability(input: String): Boolean {//функия проверки возможно ли съесть чужую шашку
        val player = players[currentPlayerIndex]
        val conv = converter(input)//преобраует ход в индексы для доски
        val startPathLetter = conv[0]
        val startPathNumber = conv[1]
        val finalPathLetter = conv[2]
        val finalPathNumber = conv[3]

        val isValidStep = if (player.suit == PawnColor.WHITE) {
            finalPathNumber - startPathNumber == -1 && kotlin.math.abs(finalPathLetter - startPathLetter) ==1
        } else {
            finalPathNumber - startPathNumber == 1 && kotlin.math.abs(finalPathLetter - startPathLetter) == 1
        }

        return isValidStep &&
                chessBoard[finalPathNumber][finalPathLetter] != PawnColor.NONE &&
                chessBoard[finalPathNumber][finalPathLetter] != player.suit
    }

    private fun invalid(): String {
        println("Invalid Input")
        println("${players[currentPlayerIndex].name}'s turn:")
        return readln()
    }

    private fun move(input: String): String {//функция передвижения по доске
        val player = players[currentPlayerIndex]
        val reformedMove = editingMove(input)
        if (reformedMove[0] == -1) return "exit"
        val startRow = reformedMove[1]
        val startColum = reformedMove[0]
        val endRow = reformedMove[3]
        val endColum = reformedMove[2]

        chessBoard[startRow][startColum] = PawnColor.NONE//установка пустого значения на стартовую позицию
        chessBoard[endRow][endColum] = player.suit
        val win = win()
        if (win == "White Wins!" || win == "Black Wins!") {
            board.printBoard()
            println("$win\nBye!")
            return "exit"
        }
        val stalemate = stalemate()
        if (!stalemate) {
            board.printBoard()
            println("Stalemate!\n" + "Bye!")
            return "exit"
        }

        return ""
    }

    private fun editingMove(input: String): List<Int> {
        val player = players[currentPlayerIndex]
        var currentInput = input
        while (true) {
            val reformedMove = converter(currentInput).toMutableList()
            val startRow = reformedMove[1]
            val startColum = reformedMove[0]
            val endRow = reformedMove[3]
            val endColum = reformedMove[2]

            val isJumping = kotlin.math.abs(startRow - endRow) == 2 &&
                    chessBoard[(startRow + endRow) / 2][startColum] != PawnColor.NONE

            when {
                // 1. Принадлежит ли пешка текущему игроку (включая случай, если клетка пустая)
                chessBoard[startRow][startColum] != player.suit -> {
                    currentInput = invalidForEditingMove(currentInput)
                    if (currentInput == "exit") {
                        reformedMove[0] = -1
                        return reformedMove
                    }
                }
                // 2. Нельзя ходить прямо на занятую клетку или перепрыгивать через пешку
                (chessBoard[endRow][endColum] != PawnColor.NONE && startColum == endColum) || isJumping -> {
                    currentInput = invalid()
                    if (currentInput == "exit") {
                        reformedMove[0] = -1
                        return reformedMove
                    }
                }
                else -> return reformedMove
            }

            currentInput = correctMove(currentInput)
            if (currentInput == "exit") {
                reformedMove[0] = -1
                return reformedMove
            }
        }
    }

    private fun invalidForEditingMove(input: String): String {
        val color = if (players[currentPlayerIndex].suit == PawnColor.WHITE) "white" else "black"
        println("No $color pawn at ${input.substring(0, 2)}")
        println("${players[currentPlayerIndex].name}'s turn:")
        return readln()
    }

    private fun converter(input: String): List<Int> {//функция преобразует строковый ход в индексы для доски
        val result = mutableListOf<Int>()
        for (part in input) {
            val partValue = meaningsTranslation[part] ?: 0
            result.add(partValue)
        }
        return result
    }

    private fun win(): String {
        when {
            chessBoard[0].contains(PawnColor.WHITE) || chessBoard.flatten()
                .none { it == PawnColor.BLACK } -> return "White Wins!"

            chessBoard[7].contains(PawnColor.BLACK) || chessBoard.flatten()
                .none { it == PawnColor.WHITE } -> return "Black Wins!"
        }
        return ""
    }

    private fun stalemate(): Boolean {
        val player = players[currentPlayerIndex]
        for (row in chessBoard.indices) {
            for (colum in chessBoard[row].indices) {
                val el = chessBoard[row][colum]
                if (el != player.suit && el != PawnColor.NONE) {
                    val nextRow = if (el == PawnColor.WHITE) row - 1 else row + 1
                    if (nextRow in 0..7) {
                        if (chessBoard[nextRow][colum] == PawnColor.NONE) return true
                        for (offset in listOf(-1, 1)) {
                            val targetCol = colum + offset
                            if (targetCol in 0..7 && chessBoard[nextRow][targetCol] == player.suit) return true
                        }
                    }
                }
            }
        }
        return false
    }

}

