import modelo.Libro
import modelo.Prestamo
import modelo.Usuario
import utiles.Depurar
import java.time.LocalDate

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
                "5" -> registrarPrestamo()
                "6" -> devolverLibro()
                "7" -> listarPrestamo()
                "8" -> buscarLibro()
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
        var id = 0
        do {
            id = Depurar.leerInt("Introduce el ID del libro:")
            if (buscarIDLibro(id)) {
                println("Este ID ya esta en uso")
            }
        } while (buscarIDLibro(id))
        val titulo = Depurar.leerString("Introduce el nombre del libro: ")
        val autor = Depurar.leerString("Introduce el autor del libro: ")

        libros.add(Libro(id, titulo, autor))
        println("Libro $titulo registrado correctamente")
    }

    private fun buscarIDLibro(idNuevo: Int): Boolean {
        if (libros.isEmpty()) {
            return false
        }
        for (libro in libros) {
            if (libro.id == idNuevo) {
                return true
            }
        }
        return false
    }

    private fun registrarUsuario() {
        var id = 0
        do {
            id = Depurar.leerInt("Introduce el ID del usuario:")
            if (buscarIDUsuario(id)) {
                println("Este ID ya esta en uso")
            }
        } while (buscarIDUsuario(id))
        val nombre = Depurar.leerString("Introduce el nombre del usuario: ")
        val apellido = Depurar.leerString("Introduce el apellido del usuario: ")

        usuarios.add(Usuario(id, nombre, apellido))
        println("Usuario $nombre registrado correctamente")
    }

    private fun buscarIDUsuario(idNuevo: Int): Boolean {
        if (usuarios.isEmpty()) {
            return false
        }
        for (libro in usuarios) {
            if (libro.id == idNuevo) {
                return true
            }
        }
        return false
    }

    private fun listarLibro() {
        if (libros.isEmpty()) {
            println("No hay libros registrados")
            return
        }
        var i = 0
        for (libro in libros) {
            i++
            println("$i - ${libro.toString()}")
        }
    }

    private fun listarUsuario() {
        if (usuarios.isEmpty()) {
            println("No hay usuarios registrados")
            return
        }
        var i = 0
        for (usuario in usuarios) {
            i++
            println("$i - ${usuario.toString()}")
        }
    }

    private fun registrarPrestamo() {
        if (usuarios.isEmpty()) {
            println("No hay usuarios registrados")
            return
        }
        if (libros.isEmpty()) {
            println("No hay libros registrados")
            return
        }

        if (libros.all { !it.disponible }) {
            println("Todos los libros estan prestados")
            return
        }
        var idLibro = 0
        do {
            var disponible = true
            idLibro = Depurar.leerInt("Introduce el ID del libro que quieres prestar:")
            if (!buscarIDLibro(idLibro)) {
                println("No se encuentra un libro con ese ID")
            } else if (libros.find { it.id == idLibro }?.disponible == false) {
                println("Este libro no esta disponible")
                return
            }
        } while (!buscarIDLibro(idLibro))
        var idUsuario = 0
        do {
            idUsuario = Depurar.leerInt("Introduce el ID del usuario que va a hacer el prestamo:")
            if (!buscarIDUsuario(idUsuario)) {
                println("No se encuentra un usuario con ese ID")
            }
        } while (!buscarIDUsuario(idUsuario))
        val fechaPrestamo = LocalDate.now().toString()

        prestamos.add(Prestamo(idLibro, idUsuario, fechaPrestamo))
        libros.find { it.id == idLibro }?.disponible = false
        println("Préstamo realizado")
    }

    private fun devolverLibro() {
        if (prestamos.all { it.devuelto } || prestamos.isEmpty()) {
            println("No hay prestamos activos")
            return
        }
        var idLibro = 0
        do {
            var disponible = true
            idLibro = Depurar.leerInt("Introduce el ID del libro que quieres devolver:")
            if (!buscarIDLibro(idLibro)) {
                println("No se encuentra un libro con ese ID")
            } else if (libros.find { it.id == idLibro }?.disponible == true) {
                println("Este libro no esta prestado")
                return
            }
        } while (!buscarIDLibro(idLibro))

        prestamos.find { it.idLibro == idLibro }?.devuelto = true
        libros.find { it.id == idLibro }?.disponible = true
        println("Libro Devuelto")
    }

    private fun listarPrestamo() {
        if (prestamos.isEmpty()) {
            println("No hay prestamos activos")
            return
        }
        var i = 0
        for (prestamo in prestamos) {
            if (prestamo.devuelto == false) {
                i++
                println(
                    "$i:\n" +
                            "Titulo: ${libros.find { it.id == prestamo.idLibro }?.titulo}\n" +
                            "Nombre y Apellido: ${usuarios.find { it.id == prestamo.idUsuario }?.nombre + " " + usuarios.find { it.id == prestamo.idUsuario }?.apellidos}\n" +
                            "Fecha Préstamo: ${prestamo.fechaPrestamo}"
                )
            }
        }
    }

    private fun buscarLibro() {
        if (libros.isEmpty()) {
            println("No hay libros registrados")
            return
        }
        val busqueda = Depurar.leerString("Introduce el libro que quieres buscar.")
        val resultados = libros.filter { it.titulo.contains(busqueda, ignoreCase = true) }
        var i = 0
        if (resultados.isEmpty()) {
            println("No hay resultados")
        } else {
            for (libro in resultados) {
                i++
                println("$i - ${libro.toString()}")
            }
        }
    }
}