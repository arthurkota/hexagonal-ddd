package br.com.kota.hexagonal.infra.adapters.outbound.persistence.entities

import br.com.kota.hexagonal.domain.enums.TipoProposta
import br.com.kota.hexagonal.domain.models.Proposta
import br.com.kota.hexagonal.domain.values.PropostaId
import jakarta.persistence.*
import java.util.UUID

@Entity
class PropostaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID,

    @Enumerated(EnumType.STRING)
    val tipo: TipoProposta,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agenda_id")
    val agenda: AgendaEntity? = null,

    @OneToMany(mappedBy = "proposta", cascade = [CascadeType.ALL], orphanRemoval = true)
    val etapas: MutableList<EtapaEntity> = mutableListOf(),

    @OneToMany(mappedBy = "proposta", cascade = [CascadeType.ALL], orphanRemoval = true)
    val pessoas: MutableList<PessoaPropostaEntity> = mutableListOf()
) {
    companion object {
        fun fromDomain(model: Proposta): PropostaEntity =
            PropostaEntity(
                id = model.id.value,
                tipo = model.tipo,
            )
    }

    fun toDomain(): Proposta {
        return when (this.tipo) {
            TipoProposta.SUBGRUPO -> {
                Proposta.Subgrupo(
                    id = PropostaId(this.id),
                )
            }
        }
    }
}