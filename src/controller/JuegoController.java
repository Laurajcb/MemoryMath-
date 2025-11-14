package controller;

import model.*;
import view.JuegoUI;

import javax.swing.*;

public class JuegoController {
    private Juego juego;
    private JuegoUI vista;

    public JuegoController(Juego juego, JuegoUI vista) {
        this.juego = juego;
        this.vista = vista;

        inicializarEventos();
    }

    private void inicializarEventos() {
        JButton[] botones = vista.getBotones();

        for (int i = 0; i < botones.length; i++) {
            int index = i;
            botones[i].addActionListener(e -> manejarClic(index));
        }
    }

    private boolean bloqueado = false; // campo en la clase controller para bloquear clicks mientras corre el timer

    private void manejarClic(int index) {
        if (bloqueado) {
            System.out.println("Ignorado click: controlador bloqueado por timer");
            return;
        }

        boolean acierto = juego.seleccionarCarta(index);

        actualizarVista();

        // Solo programar el timer si ya se completó la pareja (es decir, cartaSeleccionada volvió a null)
        // y además el resultado fue FALLO (no acierto).
        // Si acierto==false pero getCartaSeleccionada()!=null => fue primer clic: NO timer.
        boolean huboSegundaCarta = (juego.getCartaSeleccionada() == null);

        if (!acierto && huboSegundaCarta) {
            bloqueado = true; // evita que el usuario haga clicks mientras esperamos
            Timer t = new Timer(2000, e -> {
                for (int i = 0; i < juego.getCartas().size(); i++) {
                    Carta carta = juego.getCartas().get(i);
                    if (!carta.isEncontrada()) {
                        carta.setRevelada(false);
                    }
                }
                actualizarVista();
                bloqueado = false; // liberar clicks
                ((Timer)e.getSource()).stop();
            });
            t.setRepeats(false);
            t.start();
        }
    }



    private void actualizarVista() {
        for (int i = 0; i < juego.getCartas().size(); i++) {
            vista.actualizarCarta(i, juego.getCartas().get(i));
        }

        vista.actualizarPuntaje(juego.getPuntaje());
        vista.actualizarIntentos(juego.getIntentos());
    }
}
