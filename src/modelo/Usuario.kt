package modelo

class Usuario(val id: Int,val nombre: String,val apellidos: String) {
    override fun toString(): String {
        return "ID: $id, Nombre: $nombre, Apellidos: $apellidos"
    }
}