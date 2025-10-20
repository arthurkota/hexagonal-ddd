package br.com.kota.hexagonal.infra.adapters.outbound.persistence.jpa

import br.com.kota.hexagonal.infra.adapters.outbound.persistence.entities.AgendaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface AgendaJpaRepository: JpaRepository<AgendaEntity, Int>