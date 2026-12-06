import modelo.Libro
import modelo.Prestamo
import modelo.Usuario
import utiles.Depurar

object Biblioteca {
    val prestamos = mutableListOf<Prestamo>()
    val usuarios = mutableListOf<Usuario>()
    val libros = mutableListOf<Libro>()
    fun comenzar() {
        var salir = false
        while (!salir) {
            val opcion = Depurar.leerString(menu())
            when (opcion) {
                "0" -> salir = true
                "1" -> registrarLibro()
                "2" -> registrarUsuario()
                "3" -> listarLibro()
                "4" -> listarUsuario()
                "5" -> salir = true
                "6" -> salir = true
                "7" -> salir = true
                "8" -> salir = true
            }
        }
        println("Cerrando biblioteca...")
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

    private fun registrarLibro() {
        var id=0
        do {
        id = Depurar.leerInt("Introduce el id del libro:")
        }while (idLibroRepetido(id))
        val titulo = Depurar.leerString("Introduce el nombre del libro: ")
        val autor = Depurar.leerString("Introduce el autor del libro: ")

        libros.add(Libro(id, titulo, autor))
        println("Libro $titulo registrado correctamente")
    }

    private fun idLibroRepetido(idNuevo: Int): Boolean {
        if (libros.isEmpty()) {
            return false
        }
        for (libro in libros) {
            if (libro.id == idNuevo) {
                println("Este id ya esta en uso")
                return true
            }
        }
        return false
    }

    private fun registrarUsuario() {
        var id=0
        do {
            id = Depurar.leerInt("Introduce el id del usuario:")
        }while (idUsuarioRepetido(id))
        val nombre = Depurar.leerString("Introduce el nombre del usuario: ")
        val apellido = Depurar.leerString("Introduce el apellido del usuario: ")

        usuarios.add(Usuario(id, nombre, apellido))
        println("Usuario $nombre registrado correctamente")
    }

    private fun idUsuarioRepetido(idNuevo: Int): Boolean {
        if (usuarios.isEmpty()) {
            return false
        }
        for (libro in usuarios) {
            if (libro.id == idNuevo) {
                println("Este id ya esta en uso")
                return true
            }
        }
        return false
    }

    private fun listarLibro() {
        var i = 0
        for (libro in libros) {
            println("$i - ${libro.toString()}")
        }
    }
    private fun listarUsuario() {
        var i = 0
        for (usuario in usuarios) {
            i++
            println("$i - ${usuario.toString()}")
        }
    }

}