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
