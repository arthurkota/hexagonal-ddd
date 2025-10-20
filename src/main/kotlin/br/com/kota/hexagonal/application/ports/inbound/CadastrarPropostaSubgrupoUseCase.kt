package br.com.kota.hexagonal.application.ports.inbound

import br.com.kota.hexagonal.application.dto.CadastrarPropostaSubgrupoCommand

interface CadastrarPropostaSubgrupoUseCase {
    operator fun invoke(command: CadastrarPropostaSubgrupoCommand)
}