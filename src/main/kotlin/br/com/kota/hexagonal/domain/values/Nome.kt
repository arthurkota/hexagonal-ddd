package br.com.kota.hexagonal.domain.values

@JvmInline
value class Nome(val value: String) {
    init {
        require(value.isNotBlank()) { "Nome não pode ser vazio." }
        require(value.length <= 255) { "Nome deve ter até 255 caracteres." }
    }
}
