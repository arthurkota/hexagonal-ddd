package br.com.kota.hexagonal.domain.values

import java.util.UUID

@JvmInline
value class PessoaId(val value: UUID) {
    override fun toString(): String {
        return value.toString()
    }
}