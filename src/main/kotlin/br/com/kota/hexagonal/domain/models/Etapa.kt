package br.com.kota.hexagonal.domain.models

import br.com.kota.hexagonal.domain.enums.TipoEtapa
import br.com.kota.hexagonal.domain.values.EtapaId
import java.time.Instant

sealed class Etapa {
    abstract val id: EtapaId
    abstract val tipo: TipoEtapa
    abstract val dataHoraInicio: Instant
    abstract val dataHoraFim: Instant?

    data class Inclusao(
        override val id: EtapaId,
        override val dataHoraFim: Instant? = null,
    ) : Etapa() {
        override val tipo: TipoEtapa = TipoEtapa.INCLUSAO
        override val dataHoraInicio: Instant = Instant.now()

        companion object {
            fun criar(): Etapa = Inclusao(EtapaId.novo())
        }
    }
}