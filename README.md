# Buscaminas con Interfaz Gráfica (JavaFX)

Proyecto de programación en Java que implementa el clásico juego del **Buscaminas** con una interfaz gráfica moderna utilizando **JavaFX**. El juego incluye lógica de tablero, gestión de minas, banderas y eventos de ratón.

## 🛠️ Tecnologías y Herramientas
*   **Lenguaje:** Java (JDK 17)
*   **Framework de UI:** JavaFX
*   **Estilos:** CSS para JavaFX
*   **IDE:** Apache NetBeans

## 🎯 Funcionalidades y Conceptos Aplicados

1.  **Interfaz Gráfica (JavaFX):**
    *   Uso de `GridPane` para crear un tablero de 5x5 casillas.
    *   Uso de `HBox` para el panel superior con el estado del juego y el botón de reinicio.
    *   Uso de `Scene` y `Stage` para la ventana principal.

2.  **Lógica del Juego:**
    *   Uso de **matrices booleanas** para gestionar las minas, las casillas reveladas y las banderas.
    *   Generación aleatoria de minas al inicio de la partida.
    *   Cálculo de minas adyacentes para mostrar el número correspondiente.

3.  **Manejo de Eventos:**
    *   Uso de expresiones lambda (`e -> ...`) para manejar los clics en las casillas.
    *   Detección de clic izquierdo (revelar) y clic derecho (poner bandera) con `MouseButton`.

4.  **Estilos CSS:**
    *   Uso de un archivo `.css` externo para personalizar los colores, fuentes y efectos hover de los botones y el panel.

## 🚀 Cómo ejecutar el proyecto
1. Abre el proyecto en Apache NetBeans.
2. Asegúrate de tener configurado JavaFX en el proyecto (el SDK de JavaFX).
3. Ejecuta la clase `BuscaminasFX.java`.
4. Juega al Buscaminas: clic izquierdo para revelar, clic derecho para poner bandera.

----------------------------------------------------------------------------------------------------------

# Minesweeper with Graphical Interface (JavaFX)

Java programming project that implements the classic **Minesweeper** game with a modern graphical interface using **JavaFX**. The game includes board logic, mine management, flags, and mouse events.

## 🛠️ Technologies and Tools
*   **Language:** Java (JDK 17)
*   **UI Framework:** JavaFX
*   **Styling:** JavaFX CSS
*   **IDE:** Apache NetBeans

## 🎯 Features and Applied Concepts

1.  **Graphical Interface (JavaFX):**
    *   Use of `GridPane` to create a 5x5 grid of cells.
    *   Use of `HBox` for the top panel with game status and the reset button.
    *   Use of `Scene` and `Stage` for the main window.

2.  **Game Logic:**
    *   Use of **boolean matrices** to track mines, revealed cells, and flags.
    *   Random mine generation at the start of each game.
    *   Adjacent mine calculation to display the corresponding count.

3.  **Event Handling:**
    *   Use of lambda expressions (`e -> ...`) to handle cell clicks.
    *   Left-click (reveal) and right-click (place flag) detection using `MouseButton`.

4.  **CSS Styling:**
    *   Use of an external `.css` file to customize button and panel colors, fonts, and hover effects.

## 🚀 How to Run the Project
1. Open the project in Apache NetBeans.
2. Make sure JavaFX is configured in the project (the JavaFX SDK).
3. Run the `BuscaminasFX.java` class.
4. Play Minesweeper: left-click to reveal, right-click to place a flag.
