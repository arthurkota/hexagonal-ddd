package br.com.kota.hexagonal.application.dto

import java.util.UUID

data class CadastrarPropostaSubgrupoCommand(
    val agendaId: Int,
    val pessoaId: UUID,
)