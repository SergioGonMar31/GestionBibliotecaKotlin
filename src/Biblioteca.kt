import modelo.Libro
import modelo.Prestamo
import modelo.Usuario
import utiles.Depurar

object Biblioteca {
    val prestamos = mutableListOf<Prestamo>()
    val usuarios = mutableListOf<Usuario>()
    val libros = mutableListOf<Libro>()
    fun comenzar(){
        var salir = false
        while(!salir){
            val opcion = Depurar.leerString(menu())
            when(opcion){
                "0" -> salir = true
                "1" -> salir = true
                "2" -> salir = true
                "3" -> salir = true
                "4" -> salir = true
                "5" -> salir = true
                "6" -> salir = true
                "7" -> salir = true
                "8" -> salir = true
            }
        }
    }


    private fun menu(): String {
        return "===== SISTEMA DE BIBLIOTECA =====\n" +
                "1. Registrar libro\n" +
                "2. Registrar usuario\n" +
                "3. Listar libros\n" +
                "4. Listar usuarios\n" +
                "5. Realizar préstamo\n" +
                "6. Devolver libro\n" +
                "7. Consultar préstamos activos\n" +
                "8. Buscar libro\n" +
                "0. Salir\n" +
                "Seleccione una opción:"
    }
}