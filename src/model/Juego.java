package model;

import java.util.*;

public class Juego {
    private List<Carta> cartas;
    private int puntaje;
    private int intentos;
    private Carta cartaSeleccionada;
    private int cartaSeleccionadaIndex = -1;


    public Juego(int cantidadCartas) {
        GeneradorOperaciones generador = new GeneradorOperaciones();
        List<String> contenidos = generador.generarCartas(cantidadCartas);
        System.out.println(contenidos);

        cartas = new ArrayList<>();
        for (String c : contenidos)
            cartas.add(new Carta(c));

        puntaje = 0;
        intentos = cantidadCartas;
    }

    public List<Carta> getCartas() {
        return cartas;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getIntentos() {
        return intentos;
    }


    public Carta getCartaSeleccionada() {
        return cartaSeleccionada;
    }

    public boolean seleccionarCarta(int index) {
        Carta seleccionada = cartas.get(index);
        System.out.println("Carta seleccionada: " + seleccionada.getContenido() +
                " | revelada=" + seleccionada.isRevelada() +
                " | encontrada=" + seleccionada.isEncontrada());

        if (seleccionada.isRevelada() || seleccionada.isEncontrada()) {
            System.out.println("Carta ya revelada o encontrada, no se puede volver a seleccionar.");
            return false;
        }

        seleccionada.setRevelada(true);
        System.out.println("Carta " + seleccionada.getContenido() + " revelada.");


        if (cartaSeleccionada == null) {
            cartaSeleccionada = seleccionada;
            System.out.println("Primera carta seleccionada: " + cartaSeleccionada.getContenido());
            return false;
        } else {
            intentos--;
            System.out.println("Segunda carta seleccionada: " + seleccionada.getContenido());
            boolean acierto = esPar(cartaSeleccionada, seleccionada);
            System.out.println("acierto de las cartas: " + acierto);

            if (acierto) {
                cartaSeleccionada.setEncontrada(true);
                seleccionada.setEncontrada(true);
                puntaje += 10;
            } else {
                puntaje -= 2;
            }

            cartaSeleccionada = null;
            System.out.println("Reinicia las cartaSeleccionada para siguiente turno.");
            return acierto;
        }
    }

    private boolean esPar(Carta c1, Carta c2) {
        String cont1 = c1.getContenido();
        String cont2 = c2.getContenido();

        boolean c1EsNumero = esNumero(cont1);
        boolean c2EsNumero = esNumero(cont2);

        // Caso 1: una carta es número y la otra operación
        if (c1EsNumero && !c2EsNumero) {
            int numero = Integer.parseInt(cont1);
            int resultadoOperacion = evaluarOperacion(cont2);
            System.out.println("Evaluando si " + numero + " == " + resultadoOperacion);
            return numero == resultadoOperacion;

        } else if (!c1EsNumero && c2EsNumero) {
            int numero = Integer.parseInt(cont2);
            int resultadoOperacion = evaluarOperacion(cont1);
            return numero == resultadoOperacion;
        }

        // Caso 2: ambas son números o ambas son operaciones → no hay pareja
        return false;
    }

    // Verifica si un String es un número entero válido
    private boolean esNumero(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    private int evaluarOperacion(String op) {
        String[] partes = op.split(" ");

        int a = Integer.parseInt(partes[0]);
        int b = Integer.parseInt(partes[2]);
        return switch (partes[1]) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "x" -> a * b;
            default -> 0;
        };
    }


}
