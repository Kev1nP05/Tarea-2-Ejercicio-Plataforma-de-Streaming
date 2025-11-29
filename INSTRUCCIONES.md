# Ejercicio Práctico de POO: Plataforma de Streaming

¡Bienvenido/a al ejercicio de Programación Orientada a Objetos!

Tu misión es tomar este proyecto base, que simula una plataforma de streaming de películas y series, para encontrar sus errores, corregirlos y añadir nuevas funcionalidades.

## 🎯 Objetivos de Aprendizaje

-   Aplicar los conceptos de **Abstracción, Encapsulamiento y Polimorfismo**.
-   Manejar **relaciones entre clases** (Asociación, Agregación, Composición).
-   Diferenciar y usar correctamente **arrays y `ArrayList`**.
-   Implementar algoritmos de **búsqueda y gestión de colecciones**.
-   Entender y corregir **errores comunes** de lógica y de entrada/salida.
-   Utilizar atributos y métodos **`static`** y constantes (`final`).

---

## 🛠️ Tarea 1: Corrección de Errores (Bugs)

El proyecto tiene varios errores intencionados. Tu primer trabajo es encontrarlos, entender por qué ocurren y solucionarlos.

1.  **Bug en el Menú Principal (`Main.java`):**
    -   **Problema:** Cuando ejecutas el programa y seleccionas la opción `2. Buscar un contenido por título`, el programa no te deja escribir el título y falla.
    -   **Pista:** Investiga cómo funciona la clase `Scanner` después de leer un número (`nextInt()`) y antes de leer texto (`nextLine()`). ¿Qué queda en el "buffer" de entrada?

2.  **Error de Encapsulamiento (`Pelicula.java`):**
    -   **Problema:** Uno de los principios fundamentales de la POO es el encapsulamiento, que dice que los atributos de una clase deben ser privados. La clase `Pelicula` no respeta este principio.
    -   **Pista:** Revisa los modificadores de acceso de sus atributos. Deberás cambiar uno a `private` y generar sus métodos `get` y `set` correspondientes. No olvides actualizar el código que usaba ese atributo directamente.

3.  **Fallo al Agregar Favoritos (`Usuario.java`):**
    -   **Problema:** El método `agregarFavorito` en la clase `Usuario` tiene dos fallos graves:
        1.  Si intentas agregar más de 5 películas favoritas, el programa se detiene con una excepción (`ArrayIndexOutOfBoundsException`).
        2.  Permite agregar la misma película a favoritos varias veces.
    -   **Pista:** El problema radica en que se está usando un array de tamaño fijo. ¿Qué estructura de datos sería más flexible para una lista que puede crecer?

---

## 🚀 Tarea 2: Implementación de Funcionalidades

Una vez corregidos los errores, es hora de añadir nuevo código y mejorar la plataforma.

1.  **Refactorizar `Usuario.java`:**
    -   **Objetivo:** Soluciona permanentemente el problema de la Tarea 1.3. Cambia el array `ContenidoAudiovisual[] favoritos` por un `ArrayList<ContenidoAudiovisual>`.
    -   **Pasos:**
        -   Modifica la declaración del atributo.
        -   Adapta el constructor si es necesario.
        -   Reescribe el método `agregarFavorito` para que use los métodos de `ArrayList` (`.add()`) y para que **verifique si un contenido ya existe** antes de añadirlo (`.contains()`).
        -   Actualiza el método `mostrarFavoritos`.

2.  **Implementar Búsquedas (`PlataformaStreaming.java`):**
    -   **Objetivo:** Los métodos `buscarContenidoPorTitulo(String titulo)` y `buscarUsuarioPorUsername(String username)` no están implementados.
    -   **Pasos:**
        -   Completa la lógica dentro de ambos métodos. Debes recorrer el `ArrayList` correspondiente (`catalogo` o `usuarios`).
        -   Para la búsqueda de títulos, la comparación no debe distinguir entre mayúsculas y minúsculas (usa `equalsIgnoreCase`).
        -   Si encuentras el objeto, devuélvelo. Si el bucle termina y no lo encuentras, devuelve `null`.

3.  **Habilitar el Inicio de Sesión (`Main.java`):**
    -   **Objetivo:** Implementar un flujo básico de inicio de sesión para el usuario.
    -   **Pasos:**
        -   En el `case 3` del menú principal, pide al usuario su `username`.
        -   Usa el método `plataforma.buscarUsuarioPorUsername()` que acabas de implementar.
        -   Si el usuario existe, muéstrale un **nuevo sub-menú** con opciones como "Ver mis favoritos" o "Añadir un favorito". Si no existe, informa del error.

4.  **Crear una Nueva Clase (`contenido` package):**
    -   **Objetivo:** Demostrar que entiendes la herencia y la abstracción.
    -   **Pasos:**
        -   Crea una nueva clase `Documental` que herede de `ContenidoAudiovisual`.
        -   Añadele un atributo propio, como `String tema` (ej: "Naturaleza", "Ciencia", "Historia").
        -   Implementa el método `mostrarDetalles()` para que muestre la información del documental.
        -   Ve a `Main.java` y añade un nuevo documental a la plataforma en el método `precargarDatos()`. El resto del programa debería funcionar sin cambios gracias al **polimorfismo**.

---

### Extra (Avanzado)

-   **Array Multidimensional:** La clase `PlataformaStreaming` tiene un array `boolean[][] historialDeVistas`. Piensa cómo podrías usarlo. Necesitarías una forma de mapear un `Usuario` y un `ContenidoAudiovisual` a un índice `[i][j]`. ¿Cómo podrías implementar un método `marcarVisto(Usuario u, ContenidoAudiovisual c)`?

¡Mucho éxito!
