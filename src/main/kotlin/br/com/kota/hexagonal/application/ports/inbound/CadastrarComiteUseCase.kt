package br.com.kota.hexagonal.application.ports.inbound

interface CadastrarComiteUseCase {
    operator fun invoke(nome: String)
}