# 📚 Gestión de Biblioteca en Kotlin
 
Aplicación de consola desarrollada en **Kotlin** para gestionar una biblioteca sencilla: registro de libros y usuarios, préstamos, devoluciones y búsqueda de libros.
 
El programa muestra un menú interactivo con las siguientes opciones:
 
| Opción | Acción |
|:------:|--------|
| `1` | Registrar libro |
| `2` | Registrar usuario |
| `3` | Listar libros |
| `4` | Listar usuarios |
| `5` | Realizar préstamo |
| `6` | Devolver libro |
| `7` | Consultar préstamos activos |
| `8` | Buscar libro por título |
| `0` | Salir |
 
### Detalles de cada operación
 
- **Registrar libro / usuario:** se pide un ID numérico y se vuelve a solicitar mientras ya esté en uso. Después se piden título y autor (libro) o nombre y apellidos (usuario).
- **Listar:** muestra los elementos numerados. En los libros se indica si están *Disponibles* o *Prestados*.
- **Realizar préstamo:** comprueba que existan usuarios y libros, y que haya al menos un libro disponible. Solicita el ID del libro y del usuario, guarda la fecha actual del préstamo y marca el libro como no disponible.
- **Devolver libro:** valida que haya préstamos activos y que el libro indicado esté realmente prestado; lo marca como devuelto y vuelve a dejarlo disponible.
- **Consultar préstamos activos:** muestra título, nombre y apellidos del usuario y fecha de cada préstamo no devuelto.
- **Buscar libro:** búsqueda por coincidencia parcial en el título, sin distinguir mayúsculas de minúsculas.
