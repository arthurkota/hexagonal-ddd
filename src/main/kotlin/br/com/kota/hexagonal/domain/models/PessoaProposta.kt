package br.com.kota.hexagonal.domain.models

import br.com.kota.hexagonal.domain.values.PessoaId
import java.util.UUID

data class PessoaProposta(
    val id: PessoaId,
) {
    companion object {
        fun criar(id: UUID): PessoaProposta =
            PessoaProposta(
                PessoaId(id),
            )
    }
}