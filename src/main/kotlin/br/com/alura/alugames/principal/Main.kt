package org.example.br.com.alura.alugames.principal

import com.google.gson.Gson
import com.google.gson.JsonParser
import org.example.br.com.alura.alugames.modelo.InfoJogo
import org.example.br.com.alura.alugames.modelo.Jogo
import org.example.br.com.alura.alugames.servicos.ConsumoApi
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers
import java.util.Scanner


fun main() {
    val leitura = Scanner(System.`in`)
    println("Digite um código de jogo para bucasr:")
    val busca = leitura.nextLine()

    val buscaApi = ConsumoApi()
    val informacaoJogo = buscaApi.buscaJogo(busca)

    var meuJogo: Jogo? = null
    val resultado = runCatching {
        meuJogo = Jogo(
            informacaoJogo.info.title,
            informacaoJogo.info.thumb
        )
    }

    resultado.onFailure {
            println("Jogo inexistente. Tente outro id")
        }

    resultado.onSuccess {
        println("Deseja inserir uma descrição personalizada ? S/N")
        val opcao = leitura.next()
        if (opcao.equals("S", ignoreCase = true)) {
            println("Insira a descrição personalizada para o jogo:")
            val descricaoPersonalizada = leitura.next()
            meuJogo?.descricao = descricaoPersonalizada
        } else {
            meuJogo?.descricao = meuJogo.titulo
        }

        println(meuJogo)
    }

    resultado.onSuccess {
        println("Busca Finalizada com sucesso.")
    }
}