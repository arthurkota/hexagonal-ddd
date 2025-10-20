package br.com.kota.hexagonal.domain.values

import java.util.UUID

@JvmInline
value class PropostaId(val value: UUID) {
    companion object {
        fun gerar() = PropostaId(UUID.randomUUID())
    }

    override fun toString(): String {
        return value.toString()
    }
}