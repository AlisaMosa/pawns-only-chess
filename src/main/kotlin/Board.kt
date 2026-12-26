package org.example

class Board {
    val chessBoard: MutableList<MutableList<PawnColor>> = MutableList(8) { MutableList<PawnColor>(8) { PawnColor.NONE } }
    fun createBoard(){
        for (i in 0 until 8) {
            chessBoard[1][i] = PawnColor.BLACK // Черные пешки
            chessBoard[6][i] = PawnColor.WHITE // Белые пешки
        }

    }
    fun printBoard(){
        println("  +---+---+---+---+---+---+---+---+")
        for (row in 0 until 8) {
            println("${8 - row} | ${chessBoard[row].joinToString(" | ")} |")
            println("  +---+---+---+---+---+---+---+---+")
        }
        println("    a   b   c   d   e   f   g   h  ")
    }
}