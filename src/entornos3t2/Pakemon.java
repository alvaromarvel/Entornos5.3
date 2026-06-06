/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entornos3t2;

/**
 *
 * Clase principal de pakemon donde creamos nuestros Pakemons
 *
 * Estamos trabajando desde este repositorio de github
 *
 * @author Alvaro Martinez Velasco
 * @version 1.0
 *
 * @see "https://github.com/PacoIESJM/ExamDistancia.git"
 */
public class Pakemon {

    /**
     * Nombre del jugador, se pide al crear el juego
     */
    private String nombreJugador;

    /**
     * //indica si se ha pasado el juego o aún no
     */
    private boolean juegoPasado;

    /**
     * indica los pakemon que tiene el jugador en su poder
     */
    private int pakemonCapturados;

    /**
     * disponibles para capturar pakemons
     */
    private int pakeballs;

    /**
     * Constructor de la clase pakemon
     *
     * Si el nombre del jugador esta vacio se le asignara uno automaticamente
     * que sera Vago/a Inicializa el juego en false y con 0 pakemons capturados
     *
     * @param nombreIn nombre introducido desde el main
     */
    public Pakemon(String nombreIn) {
        if (nombreIn.equals("")) {
            this.nombreJugador = "Vago/a";
        } else {
            this.nombreJugador = nombreIn;
        }
        this.juegoPasado = false;
        this.pakemonCapturados = 0;
    }

    /**
     *
     * Metodo para capturar pakemons usando pakeballs
     *
     * Sino tienes pakeballs no podras capturar pakemons
     *
     * Si el pakemon se llama mew no se podra capturar el pokemon y retornara
     * false
     *
     * Si captura a un pakemon se reduciran las pakeballs en uno
     *
     * @param nombrePakemon nombre que entrara desde el main para intentar
     * capturarlo
     * @return Dependiendo de si es capturado o no saldra false no capturado o
     * true capturado
     */
    public boolean capturarPakemon(String nombrePakemon) {
        if (this.pakeballs == 0) {
            System.out.println("No se puede capturar");
            return false;
        } else if (nombrePakemon.equals("Mew")) {
            System.out.println("Casi imposible, majo");
            return false;
        } else {
            System.out.println("¡Capturado!");
            this.pakeballs--;
            return true;

        }
    }

    /**
     * Metodo para aumentar pakeballs
     *
     * Saldra un mensaje por pantalla cuando obtengas pakebalsl
     */
    public void cogerPakeball() {
        this.pakeballs++;
        System.out.println("Se ha encontrado una Pakeball");
    }

    /**
     * Metodo para comprobar si puedes ganar el juego o no
     *
     *
     * @param claveFin Parametro donde el jugador introduce la clave por
     * pantalla
     * @return Si la clave es correcta retornara que ha ganado si no tienen que
     * estudiar mas
     */
    public String decirClaveFinal(int claveFin) {
        if (claveFin == 1223424345) {
            return "¡Has ganado!";
        } else {
            return "¡Chicos, hay que estudiar más!";
        }
    }

    /**
     * Devuelve el nombre del jugador
     *
     * @return nombre del jugador
     */
    public String getNombreJugador() {
        return nombreJugador;
    }

    /**
     * Cambia el nombre del jugador
     *
     * @param nombreJugador nuevo nombre del jugador
     */
    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }

    /**
     * Metodo que comprueba si te pasaste el juego
     *
     * @return Retorna true si se lo ha pasado o false si no
     */
    public boolean isJuegoPasado() {
        return juegoPasado;
    }

    /**
     * Cambia el estado del juego pasado dependiendo de lo que se introduzca en
     * el parametro
     *
     * @param juegoPasado Si se introduce un true el juegopasado cambiara a true
     * si es un false a false
     */
    public void setJuegoPasado(boolean juegoPasado) {
        this.juegoPasado = juegoPasado;
    }

    /**
     * Metodo para ver los pakemons que tienes capturados
     *
     * @return retorna el numero de pakemons en un numero entero
     */
    public int getPakemonCapturados() {
        return pakemonCapturados;
    }

    /**
     * Establece el numero de pakemons capturados
     *
     * @param pakemonCapturados mete el numero de pakemons en un numero int para
     * cambiar el numero de pakemons capturados
     */
    public void setPakemonCapturados(int pakemonCapturados) {
        this.pakemonCapturados = pakemonCapturados;
    }

    /**
     * Metodo que te da las pakeballs actuales
     *
     * @return Retorna el numero de pakeballs en un numero entero
     */
    public int getPakeballs() {
        return pakeballs;
    }

    /**
     * Metodo para cambiar el numero de pakeballs actuales
     *
     * @param pakeballs nuevo numero de pakeballs
     */
    public void setPakeballs(int pakeballs) {
        this.pakeballs = pakeballs;
    }

}
