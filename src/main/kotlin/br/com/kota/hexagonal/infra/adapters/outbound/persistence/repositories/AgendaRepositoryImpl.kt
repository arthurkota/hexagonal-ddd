package br.com.kota.hexagonal.infra.adapters.outbound.persistence.repositories

import br.com.kota.hexagonal.application.ports.outbound.AgendaRepository
import br.com.kota.hexagonal.domain.models.Agenda
import br.com.kota.hexagonal.domain.values.AgendaId
import br.com.kota.hexagonal.infra.adapters.outbound.persistence.jpa.AgendaJpaRepository
import org.springframework.stereotype.Repository

@Repository
class AgendaRepositoryImpl(
    private val agendaJpaRepository: AgendaJpaRepository
): AgendaRepository {
    override fun findById(id: AgendaId): Agenda? {
        return agendaJpaRepository.findById(id.value)
            .map { mapper.toDomain(it) }
            .orElse(null)
    }

    override fun save(agenda: Agenda): Agenda {
        val saved = agendaJpaRepository.save(mapper.toEntity(agenda))
        return mapper.toDomain(saved)
    }
}