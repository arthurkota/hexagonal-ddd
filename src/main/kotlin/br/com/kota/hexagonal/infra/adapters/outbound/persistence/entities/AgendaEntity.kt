package br.com.kota.hexagonal.infra.adapters.outbound.persistence.entities

import br.com.kota.hexagonal.domain.models.Agenda
import br.com.kota.hexagonal.domain.values.AgendaId
import br.com.kota.hexagonal.domain.values.Periodo
import jakarta.persistence.*
import java.time.Instant

@Entity
class AgendaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    val dataHoraInicio: Instant,

    val dataHoraFim: Instant,

    @OneToMany(mappedBy = "agenda", cascade = [CascadeType.ALL], orphanRemoval = true)
    val propostas: MutableList<PropostaEntity> = mutableListOf()
) {
    companion object {
        fun fromDomain(model: Agenda): AgendaEntity =
            AgendaEntity(
                id = model.id.value,
                dataHoraInicio = model.periodo.dataHoraInicio,
                dataHoraFim = model.periodo.dataHoraFim,
                propostas = model.propostas.map { PropostaEntity.fromDomain(it) }.toMutableList()
            )
    }

    fun toDomain(): Agenda =
        Agenda(
            id = AgendaId.of(this.id),
            periodo = Periodo(this.dataHoraInicio, this.dataHoraFim),
            propostas = this.propostas.map { it.toDomain() }.toMutableList()
        )
}