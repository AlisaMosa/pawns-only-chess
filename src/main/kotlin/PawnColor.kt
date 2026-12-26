package org.example

enum class PawnColor (private val symbol: String) {
    NONE(" "),
    WHITE("W"),
    BLACK("B");
    override fun toString(): String = symbol
}