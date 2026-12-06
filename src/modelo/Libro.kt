package modelo

class Libro(val id: Int, val titulo: String,val autor: String,var disponible: Boolean = true) {

    override fun toString(): String{
        return if(disponible){
            "ID: $id, Titulo: $titulo, Autor: $autor, Disponibilidad: Disponible"
        }else{
            "ID: $id, Titulo: $titulo, Autor: $autor, Disponibilidad: Prestado"
        }
    }
}