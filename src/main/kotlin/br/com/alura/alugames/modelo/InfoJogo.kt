package org.example.br.com.alura.alugames.modelo

data class InfoJogo(val info: InfoApi) {

    override fun toString(): String {
        return info.toString()
    }
}