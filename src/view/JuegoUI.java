package view;

import model.Carta;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JuegoUI extends JFrame {
    private JPanel panelCartas;
    private JLabel lblPuntaje, lblIntentos;
    private JButton[] botones;

    public JuegoUI(List<Carta> cartas) {
        setTitle("MemoryMath");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior (info)
        JPanel panelInfo = new JPanel(new GridLayout(1, 2));
        lblPuntaje = new JLabel("Puntaje: 0");
        lblIntentos = new JLabel("Intentos: 0");
        panelInfo.add(lblPuntaje);
        panelInfo.add(lblIntentos);
        panelInfo.setBorder(BorderFactory.createEmptyBorder(10,10,10, 0));
        add(panelInfo, BorderLayout.NORTH);

        // Panel del tablero
        panelCartas = new JPanel(new GridLayout(4, 4, 10, 10));
        panelCartas.setBackground(new Color(230, 230, 230));

        botones = new JButton[cartas.size()];
        for (int i = 0; i < cartas.size(); i++) {
            JButton b = new JButton("?");
            b.setFont(new Font("Consolas", Font.BOLD, 20));
            b.setBackground(Color.LIGHT_GRAY);
            botones[i] = b;
            panelCartas.add(b);
        }
        add(panelCartas, BorderLayout.CENTER);

    }

    public JButton[] getBotones() {
        return botones;
    }

    private static final Color COLOR_ACIERTO = new Color(180, 225, 180);

    public void actualizarCarta(int index, Carta carta) {
        JButton b = botones[index];
        if (carta.isEncontrada()) {
            b.setText(carta.getContenido());
            b.setBackground(COLOR_ACIERTO);  // Carta encontrada = verde
            b.setOpaque(true);
        }
        else if (carta.isRevelada()) {
            b.setText(carta.getContenido());
            b.setBackground(Color.WHITE); // Revelada pero no encontrada
            b.setOpaque(true);
        }
        else {
            b.setText("?");
            b.setBackground(null); // Vuelve al color por defecto
            b.setOpaque(true);
        }
    }

    public void actualizarPuntaje(int p) {
        lblPuntaje.setText("Puntaje: " + p);
    }

    public void actualizarIntentos(int i) {
        lblIntentos.setText("Intentos: " + i);
    }
}
