package Class

data class Paquet(
    val id: Int,
    val destinatari: String,
    val direccioEntrega: String,
    val dataCompra: String,
    var dataEntrega: String?,
    val esDelicado: Boolean
)

