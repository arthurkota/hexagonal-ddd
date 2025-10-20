package br.com.kota.hexagonal.domain.models

import br.com.kota.hexagonal.domain.values.ComiteId
import br.com.kota.hexagonal.domain.values.ListaEmail
import br.com.kota.hexagonal.domain.values.Nome

data class Comite(
    val id: ComiteId,
    val nome: Nome,
    val destinatarios: ListaEmail,
)
