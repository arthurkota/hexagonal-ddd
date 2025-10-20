package br.com.kota.hexagonal.domain.values

@JvmInline
value class EtapaId private constructor(val value: Int) {
    companion object {
        fun of(value: Int): EtapaId = EtapaId(value)
        fun novo(): EtapaId = EtapaId(0)
    }

    override fun toString(): String = value.toString()
}