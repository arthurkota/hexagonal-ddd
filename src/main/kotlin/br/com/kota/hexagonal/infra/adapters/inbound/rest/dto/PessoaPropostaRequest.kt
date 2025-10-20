package br.com.kota.hexagonal.infra.adapters.inbound.rest.dto

import java.util.UUID

data class PessoaPropostaRequest(
    val id: UUID,
    val nome: String
) {
}