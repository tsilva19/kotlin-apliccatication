package org.example.br.com.alura.alugames.servicos

import com.google.gson.Gson
import com.google.gson.JsonParser
import org.example.br.com.alura.alugames.modelo.InfoJogo
import org.example.br.com.alura.alugames.modelo.Jogo
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers

class ConsumoApi {

    fun buscaJogo(id: String)   : InfoJogo{
        val endereco = "https://www.cheapshark.com/api/1.0/games?id=$id"

        val client: HttpClient = HttpClient.newHttpClient()

        val request = HttpRequest.newBuilder()
            .uri(URI.create(endereco))
            .header("User-Agent", "AluGames/1.0 Kotlin")
            .build()


        val response = client
            .send(request, BodyHandlers.ofString())
        val json = response.body()
        val gson = Gson()
        val jsonElement = JsonParser.parseString(json)

        val meuInfoJogo = gson.fromJson(jsonElement, InfoJogo::class.java)
        return meuInfoJogo
    }

}