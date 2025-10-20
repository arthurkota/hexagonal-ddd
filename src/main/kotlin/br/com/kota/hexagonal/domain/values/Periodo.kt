package br.com.kota.hexagonal.domain.values

import java.time.Instant

data class Periodo(val dataHoraInicio: Instant, val dataHoraFim: Instant) {
    init {
        require(dataHoraInicio.isBefore(dataHoraFim)) { "A data/hora início deve ser anterior à fim" }
    }
}
