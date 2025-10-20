package br.com.kota.hexagonal.domain.values

@JvmInline
value class AgendaId private constructor(val value: Int) {
    companion object {
        fun of(value: Int): AgendaId = AgendaId(value)
    }
}