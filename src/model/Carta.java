package model;

/**
 * Esta clase representa una carta individual en el juego de memoria "MemoryMath"
 * Cada carta tiene un operacion matematica o el resultado de alguna operacion.
 *
 * @author Laura Callejas,
 * @version 1.0
 */
public class Carta {
    private String contenido;
    private boolean revelada;
    private boolean encontrada;

    /**
     * Constructor para crear una nueva carta con un contenido específico.
     * Inicializa la carta como no revelada y no encontrada.
     *
     * @param contenido El contenido o valor que tendrá la carta.
     */
    public Carta(String contenido) {
        this.contenido = contenido;
        this.revelada = false;
        this.encontrada = false;
    }

    @Override
    public String toString() {
        return "Carta{" +
                "contenido='" + contenido + '\'' +
                ", revelada=" + revelada +
                ", encontrada=" + encontrada +
                '}';
    }

    public String getContenido() {
        return contenido;
    }

    public boolean isRevelada() {
        return revelada;
    }

    public boolean isEncontrada() {
        return encontrada;
    }

    public void setRevelada(boolean revelada) {
        this.revelada = revelada;
    }

    public void setEncontrada(boolean encontrada) {
        this.encontrada = encontrada;
    }
}
