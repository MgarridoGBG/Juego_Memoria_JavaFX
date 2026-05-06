package tarea09;

import java.io.File;
import static java.lang.Integer.parseInt;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.util.Duration;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Clase Controladora
 *
 * @author INDICAR NOMBRE DEL ALUMNO
 */
public class MemoriaController implements Initializable {

    // definición de variables internas para el desarrollo del juego
    private JuegoMemoria juego;         // instancia que controlará el estado del juego (tablero, parejas descubiertas, etc)
    private ArrayList<Button> cartas;   // array para almacenar referencias a las cartas @FXML definidas en la interfaz 
    private int segundos = 0;             // tiempo de juego
    private boolean primerBotonPulsado = false, segundoBotonPulsado = false; // indica si se han pulsado ya los dos botones para mostrar la pareja
    private int idBoton1, idBoton2;     // identificadores de los botones pulsados
    private String numImagen1, numImagen2; //Resultados de las imagénes obtenidas al pulsar los botones
    private boolean esPareja;           // almacenará si un par de botones pulsados descubren una pareja o no
    //Rutas a las imágenes
    final String rutaReverso = "tarea09/assets/interfaz/reversoCarta"; //Ruta de reverso de las cartas
    //final String rutaGanador = "tarea09/assets/interfaz/victoria.png"; //Ruta de reverso de las cartas
    final String rutaMusica = "tarea09/assets/sonidos/musica.mp3"; //Música
    //Rutas a los archivos de sonido.
    final String rutaBah = "tarea09/assets/sonidos/noPareja.mp3";
    final String rutaPareja = "tarea09/assets/sonidos/pareja.mp3";
    final String rutaTada = "tarea09/assets/sonidos/tada.mp3";
    final String rutaBye = "tarea09/assets/sonidos/bye_bye.mp3";
    private int numIntentos = 0;
    // Numero de opciones de cartas existente
    final int numOpciones = 4;
    // Valor aleatorio que determinará el conjunto de cartas a usar   
    int conjuntoCartas;

    //Variables instanciables desde la interfaz gráfica
    @FXML
    private AnchorPane main;      // panel principal (incluye la notación @FXML porque hace referencia a un elemento de la interfaz)

    @FXML
    private Button carta1, carta2, carta3, carta4, carta5, carta6, carta7, carta8, carta9, carta10, carta11, carta12, carta13, carta14, carta15, carta16;

    @FXML
    private Button botonnuevo, botonsalir;

    @FXML
    private Label intentos, tiempo;

    @FXML
    private GridPane tablero;

    // linea de tiempo para gestionar la finalización del intento al pasar 1.5 segundos
    private final Timeline finIntento = new Timeline(new KeyFrame(Duration.seconds(1.5), e -> finalizarIntento()));

    // linea de tiempo para gestionar el contador de tiempo del juego
    private Timeline contadorTiempo;    
    //Reproductor de música de la música fondo     
    MediaPlayer reproductor;

    /**
     * Método interno que configura todos los aspectos necesarios para
     * inicializar el juego.
     *
     * @param url No utilizaremos este parámetro (null).
     * @param resourceBundle No utilizaremos este parámetro (null).
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        juego = new JuegoMemoria(); // instanciación del juego (esta instancia gestionará el estado de juego)
        juego.iniciarJuego();       // comienzo de una nueva partida
        cartas = new ArrayList<>(); // inicialización del ArrayList de referencias a cartas @FXML

        // guarda en el ArrayList "cartas" todas las referencias @FXML a las cartas para gestionarlo cómodamente
        cartas.add(carta1);
        cartas.add(carta2);
        cartas.add(carta3);
        cartas.add(carta4);
        cartas.add(carta5);
        cartas.add(carta6);
        cartas.add(carta7);
        cartas.add(carta8);
        cartas.add(carta9);
        cartas.add(carta10);
        cartas.add(carta11);
        cartas.add(carta12);
        cartas.add(carta13);
        cartas.add(carta14);
        cartas.add(carta15);
        cartas.add(carta16);

        // inicialización de todos los aspectos necesarios
        //Seleccionamos a aleatoriamente el conjunto de cartas a usar
        conjuntoCartas = (int) Math.floor(Math.random() * numOpciones + 1);
        // Rellenamos todas las cartas con la imagen del reverso (y las volvemos visibles si se hubieran ocultado)
        rellenarReverso();
        // contador de tiempo de la partida (Duration indica cada cuanto tiempo se actualizará)
        contadorTiempo = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            segundos++;
            tiempo.setText(Integer.toString(segundos));
            // acciones a realizar (este código se ejecutará cada segundo)

        }));
        contadorTiempo.setCycleCount(Timeline.INDEFINITE);    // reproducción infinita
        contadorTiempo.play();                                // iniciar el contador en este momento

        // música de fondo para que se reproduzca cuando se inicia el 
        Media musica = new Media(getClass().getResource("/" + rutaMusica).toExternalForm());
        reproductor = new MediaPlayer(musica);
        reproductor.setCycleCount(MediaPlayer.INDEFINITE); //Que se reproduzca en bucle
        reproductor.play();
    }

    /**
     * Acción asociada al botón <strong>Comenzar nuevo juego</strong> que
     * permite comenzar una nueva partida.
     *
     * Incluye la notación @FXML porque será accesible desde la interfaz de
     * usuario
     *
     * @param event Evento que ha provocado la llamada a este método
     */
    @FXML
    private void reiniciarJuego(ActionEvent event) {

        // detener el contador de tiempo 
        contadorTiempo.stop();
        // Reinicializar los contadores
        segundos = 0;
        tiempo.setText("0");
        numIntentos = 0;
        intentos.setText("0");
        // detener la reproducción de la música de fondo
        reproductor.stop();
        /* hacer visibles las 16 cartas de juego ya que es posible que no todas estén visibles 
         si se encontraron parejas en la partida anterior */
        //Eliminar la imagen de victoria
        tablero.setStyle("-fx-background-image: none");
        // llamar al método initialize para terminar de configurar la nueva partida
        initialize(null, null);
    }

    /**
     * Este método deberá llamarse cuando el jugador haga clic en cualquiera de
     * las cartas del tablero.
     *
     * Incluye la notación @FXML porque será accesible desde la interfaz de
     * usuario
     *
     * @param event Evento que ha provocado la llamada a este método (carta que
     * se ha pulsado)
     */
    @FXML
    private void mostrarContenidoCasilla(ActionEvent event) {

        String cartaId = ((Button) event.getSource()).getId(); // obtener el ID de la carta pulsada
        //A partir de la ID de la carta pulsada, obtenemos su número de orden (INT) en el array de cartas
        int idBoton = parseInt(cartaId.replace("carta", "")) - 1;
        //Obtenemos el número de la imagen que corresponde a esa posición
        String numImagen = juego.getCartaPosicion(idBoton);

        //Sustituimos la imagen del reverso por la de la carta que corresponde al número
        Button cartaPulsada = cartas.get(idBoton);
        final String rutaImagen = "tarea09/assets/cartas/" + this.conjuntoCartas + "/" + numImagen + ".png";
        cambiarCarta(cartaPulsada, rutaImagen);

        // gestionar correctamente la pulsación de las cartas (si es la primera o la segunda)
        if (!primerBotonPulsado) {
            primerBotonPulsado = true;
            idBoton1 = idBoton;
            numImagen1 = numImagen;
        } else {
            idBoton2 = idBoton;
            numImagen2 = numImagen;
            if (idBoton1 != idBoton2) {
                segundoBotonPulsado = true;
            }
        }
        if (primerBotonPulsado && segundoBotonPulsado) {

            //Deshabilito todos los botones para que no puedan pulsarse hasta terminar el intento
            Iterator<Button> it = cartas.iterator();
            while (it.hasNext()) {
                Button boton = it.next();
                boton.setDisable(true);
            }
            // finalizar intento (usar el timeline para que haga la llamada transcurrido el tiempo definido)
            finIntento.play();
        }

    }

    // descubrir la imagen asociada a cada una de las cartas (y ajustar su tamaño al tamaño del botón)
    /**
     * Este método permite finalizar un intento realizado. Se pueden dar dos
     * situaciones:
     * <ul>
     * <li>Si se ha descubierto una pareja: en este caso se ocultarán las cartas
     * desapareciendo del tablero. Además, se debe comprobar si la pareja
     * descubierta es la última pareja del tablero y en ese caso terminar la
     * partida.</li>
     * <li>Si NO se ha descubierto una pareja: las imágenes de las cartas deben
     * volver a ocultarse (colocando su imagen a null).</li>
     * </ul>
     * Este método será interno y NO se podrá acceder desde la interfaz, por lo
     * que NO incorpora notación @FXML.
     */
    private void finalizarIntento() {

        if (juego.compruebaJugada(idBoton1, idBoton2)) { //Comprobamos si hay coincidencia
            reproducirSonido(rutaPareja); //Reproducimos el sonido y "borramos" las fotos
            cartas.get(idBoton1).setVisible(false);
            cartas.get(idBoton2).setVisible(false);

            if (juego.compruebaFin()) { //Comprobamos si ha terminado el juego
                juegoGanado();
            }
        } else { //Si no hay coincidencia...
            reproducirSonido(rutaBah); //Reproducimos el Bah! y volvemos a "voltear" las cartas
            cambiarCarta(cartas.get(idBoton1), rutaReverso + conjuntoCartas + ".png");
            cambiarCarta(cartas.get(idBoton2), rutaReverso + conjuntoCartas + ".png");

        }

        primerBotonPulsado = false; //Reinicilizamos los bolean de cartas pulsadas
        segundoBotonPulsado = false;
        numIntentos = numIntentos + 1; //Añadimos un intento y lo mostramos en el label correspondiente
        intentos.setText(Integer.toString(numIntentos));

        //Vuelvo a habilitar los botones.
        Iterator<Button> it = cartas.iterator();
        while (it.hasNext()) {
            Button boton2 = it.next();
            boton2.setDisable(false);
        }
    }

    /**
     * Este método permite salir de la aplicación. Debe mostrar una alerta de
     * confirmación que permita confirmar o rechazar la acción Al confirmar la
     * acción la aplicación se cerrará (opcionalmente, se puede incluir algún
     * efecto de despedida) Incluye la notación @FXML porque será accesible
     * desde la interfaz de usuario
     */
    @FXML
    private void salir() {

        // Alerta de confirmación clase Alert para elegir si se desea salir o no
        Alert confirmarSalida = new Alert(AlertType.CONFIRMATION);
        confirmarSalida.setTitle("Confirmar Salida");
        confirmarSalida.setHeaderText("¿De verdad te quieres ir?");
        confirmarSalida.setContentText("Anda, elige bien:");

        // Personalizamos los botones
        Button continuar = (Button) confirmarSalida.getDialogPane().lookupButton(ButtonType.OK);
        continuar.setText("Me quedo");
        Button salir = (Button) confirmarSalida.getDialogPane().lookupButton(ButtonType.CANCEL);
        salir.setText("Me voy");

        // Muestra el cuadro para que ss seleccione opcion
        confirmarSalida.showAndWait().ifPresent(response -> {
            // Seguimos en el aplicación
            if (response == ButtonType.OK) {
            } else { // Salimos y nos despedimos                              
                reproducirSonido(rutaBye);
                Timeline esperaSalida = new Timeline(new KeyFrame(Duration.seconds(.8), e -> Platform.exit())); //Retardamos la salida hasta que se reproduce el sonido
                esperaSalida.play();
            }
        });
    }

    private void juegoGanado() {
        // Mostramos la imagen de victoria
        tablero.setStyle("-fx-background-image: url('tarea09/assets/interfaz/victoria" + conjuntoCartas + ".png')");
        // Esperamos 1.2 segundos a reproducir el sonido de victoria "TaDA", para que no se mexcle con el de la última pareja
        Timeline esperaSonidoSalida = new Timeline(new KeyFrame(Duration.seconds(1.2), e -> reproducirSonido(rutaTada)));
        reproductor.stop();
        //Paramos el tiempo
        contadorTiempo.stop();
        esperaSonidoSalida.play();
    }

    //****MÉTODOS AUXILIARES****
    //Método para cambiar la imagen de una carta dada a partir de una ruta
    private void cambiarCarta(Button carta, String ruta) {
        Image image = new Image(getClass().getResource("/" + ruta).toExternalForm());
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(65);
        imageView.setFitWidth(65);
        carta.setGraphic(imageView);
    }

    //Método que visibiliza y rellena todas las cartas con la imagen del reverso
    private void rellenarReverso() {
        Iterator<Button> it = cartas.iterator();
        while (it.hasNext()) {
            String reversoActual = rutaReverso + conjuntoCartas + ".png";
            Image image = new Image(reversoActual);
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(65);
            imageView.setFitWidth(65);
            Button boton = it.next();
            boton.setGraphic(imageView);
            boton.setVisible(true);

        }
    }

    //Reproductor de sonidos varios
    private void reproducirSonido(String ruta) {
        Media sonido = new Media(getClass().getResource("/" + ruta).toExternalForm());
        MediaPlayer salida = new MediaPlayer(sonido);
        salida.play();
    }
}
