package org.example.br.com.alura.alugames.principal

import org.example.br.com.alura.alugames.modelo.Gamer

fun main() {
    val gamer1 = Gamer("João", "joao@example.com")
    println(gamer1)

    val gamer2 = Gamer(
        "Maria",
        "maria@example.com",
        "28/11/1990",
        "maria123")

    println(gamer2)

    gamer1.let {
        it.dataNascimento = "15/05/1995"
        it.usuario = "joao456"
    }.also {
        println(gamer1)
    }

    println(gamer1)
}