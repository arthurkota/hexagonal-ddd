package br.com.kota.hexagonal.application.usecases

import br.com.kota.hexagonal.application.dto.CadastrarPropostaSubgrupoCommand
import br.com.kota.hexagonal.application.ports.inbound.CadastrarPropostaSubgrupoUseCase
import br.com.kota.hexagonal.application.ports.outbound.AgendaRepository
import br.com.kota.hexagonal.domain.models.PessoaProposta
import br.com.kota.hexagonal.domain.models.Proposta
import br.com.kota.hexagonal.domain.values.AgendaId

class CadastrarPropostaSubgrupoUseCaseUseCaseImpl(
    private val agendaRepository: AgendaRepository
): CadastrarPropostaSubgrupoUseCase {
    override operator fun invoke(command: CadastrarPropostaSubgrupoCommand) {
        val agenda = agendaRepository.findById(AgendaId.of(command.agendaId))
            ?: throw IllegalArgumentException("Agenda não encontrada.")

        val proposta = Proposta.Subgrupo.criar(
            pessoa = PessoaProposta.criar(
                id = command.pessoaId,
            )
        )

        agenda.adicionarProposta(proposta)

        agendaRepository.save(agenda)
    }
}