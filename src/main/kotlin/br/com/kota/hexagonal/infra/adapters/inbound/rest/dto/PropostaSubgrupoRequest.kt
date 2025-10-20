package br.com.kota.hexagonal.infra.adapters.inbound.rest.dto

data class PropostaSubgrupoRequest(
    val agendaId: Int,
    val pessoa: PessoaPropostaRequest,
) {
}