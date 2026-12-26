package org.example

class Game {
    private val board=Board()

    private val players = mutableListOf<Player>()

    fun startGame(){ //регестрируем пользователя распределяем цвета запускаем игру
        board.createBoard()
        println("Pawns-Only Chess")
        println("First Player's name:")
        val nameFirstPlayer=readln()
        println("Second Player's name:")
        val nameSecondPlayer=readln()
        players.add(Player(nameFirstPlayer,PawnColor.WHITE))
        players.add(Player(nameSecondPlayer,PawnColor.BLACK))
        val gameController=GameController(board,players)
        gameController.startGame()
        println("Bye!")

    }

}