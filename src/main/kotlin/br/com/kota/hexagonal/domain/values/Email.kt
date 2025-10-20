package br.com.kota.hexagonal.domain.values

import java.util.regex.Pattern

@JvmInline
value class Email private constructor(val value: String) {
    init {
        require(value.isNotBlank()) { "E-mail não pode ser vazio" }
        require(isValid(value)) { "E-mail inválido: $value" }
    }

    companion object {
        private val EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
        )

        fun of(value: String): Email {
            return Email(value.trim().lowercase())
        }

        private fun isValid(email: String): Boolean {
            return EMAIL_PATTERN.matcher(email).matches()
        }
    }

    override fun toString(): String = value
}