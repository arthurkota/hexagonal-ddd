package br.com.kota.hexagonal.domain.models

import br.com.kota.hexagonal.domain.values.AgendaId
import br.com.kota.hexagonal.domain.values.Periodo

data class Agenda(
    val id: AgendaId,
    val periodo: Periodo,
    val propostas: MutableList<Proposta>,
) {
    fun adicionarProposta(proposta: Proposta) {
        require(!propostas.any { it.id == proposta.id }) {
            "Proposta ${proposta.id} já está associada a esta agenda"
        }
        propostas.add(proposta)
    }
}