package br.com.kota.hexagonal.application.ports.outbound

import br.com.kota.hexagonal.domain.models.Agenda
import br.com.kota.hexagonal.domain.values.AgendaId

interface AgendaRepository {
    fun findById(id: AgendaId): Agenda?
    fun save(agenda: Agenda): Agenda
}