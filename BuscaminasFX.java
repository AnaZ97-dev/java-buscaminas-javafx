package Buscaminas;

import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

// Aplicación Buscaminas.

public class BuscaminasFX extends Application {

    //----------------------------------------------
    // Variables de interfaz
    //----------------------------------------------

    private Button[][] botones;
    private Label lblEstado;
    private Button btnReiniciar;
    private Image imgBandera;
    private Image imgBomba;
    private boolean juegoTerminado;
    
    //----------------------------------------------
    // Variables del juego
    //----------------------------------------------
    private boolean[][] minas;
    private boolean[][] revelado;
    private boolean[][] bandera;

    private final int TAM = 5;
    private final int NUM_MINAS = 5;
    
    private int casillasAbiertas = 0;

    @Override
    public void start(Stage primaryStage) {
        // Inicializar matrices
        minas = new boolean[TAM][TAM];
        revelado = new boolean[TAM][TAM];
        bandera = new boolean[TAM][TAM];
        botones = new Button[TAM][TAM];
        juegoTerminado = false;    

        // Carga de recursos.
        try {
            imgBandera = new Image(getClass().getResourceAsStream("bandera.png"));
            imgBomba = new Image(getClass().getResourceAsStream("bomba.png"));
        } catch (Exception e) {
            System.out.println("Aviso: Alguna imagen no se encontró, se usará texto en su lugar.");
        }

        // Panel superior (HBox)
        lblEstado = new Label("¡Encuentra las minas!");
        lblEstado.getStyleClass().add("estado");
        
        btnReiniciar = new Button("Reiniciar Partida");
        btnReiniciar.getStyleClass().add("boton-reinicio");
        btnReiniciar.setOnAction(e -> reiniciarJuego());

        HBox panelSuperior = new HBox(15); // Espaciado entre elementos.
        panelSuperior.setAlignment(Pos.CENTER);
        panelSuperior.setPadding(new Insets(20)); // Más margen.
        panelSuperior.getChildren().addAll(lblEstado, btnReiniciar);

        // Tablero (GridPane)
        GridPane tablero = new GridPane();
        tablero.setAlignment(Pos.CENTER);
        tablero.setHgap(5); // Espacio horizontal entre celdas
        tablero.setVgap(5); // Espacio vertical entre celdas
        
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                Button btn = new Button();
                btn.setPrefSize(60, 60); // Aumento de tamaño de cada celda.
                btn.getStyleClass().add("casilla");
                
                // Variables finales para usar dentro de la expresión lambda.
                final int fila = i;
                final int col = j;

                btn.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        descubrir(fila, col);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        ponerBandera(fila, col);
                    }
                });

                botones[i][j] = btn;
                tablero.add(btn, j, i);
            }
        }

        // Colocar minas y configurar root.
        inicializarMinas();

        BorderPane root = new BorderPane();
        root.setTop(panelSuperior);
        root.setCenter(tablero);
        root.getStyleClass().add("root");

        // Escena y escenario.
        Scene scene = new Scene(root, 480, 520);
        
        // Cargar archivo CSS.
        try {
            scene.getStylesheets().add(getClass().getResource("buscaminas.css").toExternalForm());
        } catch (Exception e) {
            System.out.println("Aviso: Error al cargar buscaminas.css.");
        }

        primaryStage.setTitle("Buscaminas");
        primaryStage.setResizable(false);
        
        // Icono de la ventana.
        try {
            primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("logoBuscaminas.png")));
        } catch (Exception e) {
            System.out.println("Aviso: Error al cargar logoBuscaminas.png.");
        }

        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    //----------------------------------------------
    // Colocar minas aleatorias
    //----------------------------------------------

    /**
     * Coloca las minas en posiciones aleatorias dentro del tablero.
     * 
     * Se generan coordenadas aleatorias hasta alcanzar el número total de minas
     * definido en la constante NUM_MINAS.
     */
    private void inicializarMinas(){

        Random r = new Random();

        int minasColocadas = 0;

        while(minasColocadas < NUM_MINAS){

            int f = r.nextInt(TAM);
            int c = r.nextInt(TAM);

            if(!minas[f][c]){
                minas[f][c] = true;
                minasColocadas++;
            }
        }
    }

    //----------------------------------------------
    // Click izquierdo
    //----------------------------------------------

    /**
     * Descubre una casilla del tablero.
     * 
     * Si la casilla contiene una mina, el jugador pierde la partida y se muestran
     * todas las minas. Si no contiene mina, se muestra el número de minas
     * adyacentes.
     * 
     * También se controla la condición de victoria cuando todas las casillas
     * seguras han sido descubiertas.
     * 
     * @param fila Fila de la casilla seleccionada.
     * @param col Columna de la casilla seleccionada.
     */
    private void descubrir(int fila, int col) {
        // Ignorar clics si el juego termina, la celda ya está revelada o tiene bandera.
        if (juegoTerminado || revelado[fila][col] || bandera[fila][col]) {
            return;
        }

        revelado[fila][col] = true;
        casillasAbiertas++;
        botones[fila][col].getStyleClass().add("abierta");

        // Condición de derrota.
        if (minas[fila][col]) {
            juegoTerminado = true;
            lblEstado.setText("¡BOOM! Fin del juego.");
            lblEstado.setStyle("-fx-text-fill: #e74c3c;"); // Rojo.
            mostrarMinas();
            botones[fila][col].setStyle("-fx-background-color: #c0392b; -fx-text-fill: white;");
        } else {
            int minasAlrededor = contarMinas(fila, col);
            
            if (minasAlrededor > 0) {
                botones[fila][col].setText(String.valueOf(minasAlrededor));
                // Estilo opcional para diferenciar números.
                botones[fila][col].setStyle("-fx-text-fill: #2980b9; -fx-font-weight: bold;");
            } else {
                // Si no hay minas alrededor, descubre celdas adyacentes.
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int nf = fila + i;
                        int nc = col + j;
                        if (nf >= 0 && nf < TAM && nc >= 0 && nc < TAM) {
                            descubrir(nf, nc);
                        }
                    }
                }
            }

            // Condición de victoria.
            if (casillasAbiertas == (TAM * TAM - NUM_MINAS)) {
                juegoTerminado = true;
                lblEstado.setText("¡Victoria!");
                lblEstado.setStyle("-fx-text-fill: #27ae60;"); // Verde.
                mostrarMinas(); // Al ganar también se descubren las minas.
            }
        }
    }

    //----------------------------------------------
    // Click derecho (banderas)
    //----------------------------------------------

    /**
     * Coloca o elimina una bandera en la casilla seleccionada.
     * 
     * Las banderas permiten al jugador marcar posibles ubicaciones de minas.
     * No se permite colocar banderas en casillas que ya han sido reveladas.
     * 
     * @param fila Fila de la casilla seleccionada.
     * @param col Columna de la casilla seleccionada.
     */
    private void ponerBandera(int fila, int col) {
        if (juegoTerminado || revelado[fila][col]) {
            return;
        }

        bandera[fila][col] = !bandera[fila][col];
        
        if (bandera[fila][col]) {
            if (imgBandera != null) {
                ImageView iv = new ImageView(imgBandera);
                iv.setFitWidth(30);
                iv.setFitHeight(30);
                botones[fila][col].setGraphic(iv);
            } else {
                botones[fila][col].setText("🚩"); // Si no hay imagen.
                botones[fila][col].setStyle("-fx-text-fill: red;");
            }
        } else {
            botones[fila][col].setGraphic(null);
            botones[fila][col].setText("");
        }
    }

    //----------------------------------------------
    // Contar minas alrededor
    //----------------------------------------------

    /**
     * Cuenta el número de minas adyacentes a una casilla determinada.
     * 
     * Se recorren las ocho posiciones vecinas alrededor de la casilla indicada
     * comprobando si contienen minas.
     * 
     * @param f Fila de la casilla.
     * @param c Columna de la casilla.
     * @return Número de minas alrededor de la casilla.
     */
    private int contarMinas(int f,int c){

        int contador = 0;

        for(int i=-1;i<=1;i++){
            for(int j=-1;j<=1;j++){

                int nf = f+i;
                int nc = c+j;

                if(nf>=0 && nf<TAM && nc>=0 && nc<TAM){

                    if(minas[nf][nc]){
                        contador++;
                    }

                }
            }
        }

        return contador;
    }

    //----------------------------------------------
    // Mostrar todas las minas
    //----------------------------------------------

    /**
     * Revela todas las minas del tablero.
     * 
     * Este método se utiliza cuando el jugador pierde o cuando gana la partida,
     * mostrando la posición de todas las minas existentes.
     */
    private void mostrarMinas() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (minas[i][j]) {
                    if (imgBomba != null) {
                        ImageView iv = new ImageView(imgBomba);
                        iv.setFitWidth(30);
                        iv.setFitHeight(30);
                        botones[i][j].setGraphic(iv);
                        botones[i][j].setText("");
                    } else {
                        botones[i][j].setText("💣");
                    }
                }
            }
        }
    }
    
    /**
     * Reinicia la partida actual.
     * 
     * Se restablecen todas las estructuras de datos del juego, se limpian los
     * botones del tablero y se vuelven a colocar las minas en posiciones
     * aleatorias.
     */
    private void reiniciarJuego() {
        juegoTerminado = false;
        casillasAbiertas = 0;
        lblEstado.setText("¡Encuentra las minas!");
        lblEstado.setStyle(""); // Limpia los colores.

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                minas[i][j] = false;
                revelado[i][j] = false;
                bandera[i][j] = false;
                
                // Limpiar botones.
                botones[i][j].setText("");
                botones[i][j].setGraphic(null);
                botones[i][j].getStyleClass().remove("abierta");
                botones[i][j].setStyle(""); // Limpia estilos en línea.
            }
        }
        
        inicializarMinas();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}