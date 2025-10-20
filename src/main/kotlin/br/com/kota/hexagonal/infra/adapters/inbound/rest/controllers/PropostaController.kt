package br.com.kota.hexagonal.infra.adapters.inbound.rest.controllers

import br.com.kota.hexagonal.infra.adapters.inbound.rest.dto.PropostaSubgrupoRequest
import br.com.kota.hexagonal.application.ports.inbound.CadastrarPropostaSubgrupoUseCase
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/propostas")
class PropostaController(
    private val cadastrarPropostaSubgrupo: CadastrarPropostaSubgrupoUseCase
) {

    @PostMapping
    fun criar(@RequestBody request: PropostaSubgrupoRequest): ResponseEntity<PropostaResponse> {
        val command = CriarPropostaCommand(
            tipo = request.tipo,
            pessoas = request.pessoas.map { PessoaCommand(it.nome, it.documento, it.email) }
        )

        val proposta = criarProposta(command)
        return ResponseEntity.ok(PropostaResponse.fromDomain(proposta))
    }
}