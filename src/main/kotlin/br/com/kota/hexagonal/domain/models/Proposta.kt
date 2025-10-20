package br.com.kota.hexagonal.domain.models

import br.com.kota.hexagonal.domain.enums.TipoProposta
import br.com.kota.hexagonal.domain.values.PropostaId

sealed class Proposta {
    abstract val id: PropostaId
    abstract val tipo: TipoProposta
    abstract val etapas: List<Etapa>
    abstract val pessoas: List<PessoaProposta>

    data class Subgrupo(
        override val id: PropostaId,
        override val etapas: List<Etapa>,
        val pessoa: PessoaProposta,
    ) : Proposta() {
        override val tipo: TipoProposta = TipoProposta.SUBGRUPO
        override val pessoas: List<PessoaProposta> = listOf(pessoa)

        companion object {
            fun criar(pessoa: PessoaProposta): Proposta {
                val propostaId = PropostaId.gerar()
                val etapaInicial = Etapa.Inclusao.criar()

                return Subgrupo(
                    propostaId,
                    listOf(etapaInicial),
                    pessoa,
                )
            }
        }
    }

    data class Conglomerado(
        override val id: PropostaId,
        override val etapas: List<Etapa>,
        override val pessoas: List<PessoaProposta>,
    ) : Proposta() {
        override val tipo: TipoProposta = TipoProposta.CONGLOMERADO

        companion object {
            fun criar(pessoas: List<PessoaProposta>): Proposta {
                val propostaId = PropostaId.gerar()
                val etapaInicial = Etapa.Inclusao.criar()

                return Conglomerado(
                    propostaId,
                    listOf(etapaInicial),
                    pessoas,
                )
            }
        }
    }
}
