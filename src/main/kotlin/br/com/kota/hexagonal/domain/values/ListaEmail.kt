package br.com.kota.hexagonal.domain.values

@JvmInline
value class ListaEmail private constructor(val values: List<Email>) {
    init {
        require(values.isNotEmpty()) { "Lista de e-mail não pode ser vazia." }
        require(values.distinctBy { it.value }.size == values.size) { "." }
    }

    companion object {
        fun of(vararg emails: String): ListaEmail = of(emails.toList())

        fun of(emails: List<String>): ListaEmail {
            require(emails.isNotEmpty()) { "Email list cannot be empty." }
            val emailList = emails.map { Email.of(it) }
            return ListaEmail(emailList)
        }
    }

    fun add(email: Email): ListaEmail {
        if (values.any { it.value == email.value }) return this
        return ListaEmail(values + email)
    }

    fun remove(email: Email): ListaEmail {
        return ListaEmail(values.filterNot { it.value == email.value })
    }

    fun contains(email: Email): Boolean = values.any { it.value == email.value }

    override fun toString(): String = values.joinToString(";") { it.value }
}