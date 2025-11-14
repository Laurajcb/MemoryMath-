import controller.JuegoController;
import model.Juego;
import view.JuegoUI;

public class Main {
    public static void main(String[] args) {
        Juego modelo = new Juego(16);
        JuegoUI vista = new JuegoUI(modelo.getCartas());
        new JuegoController(modelo, vista);

        vista.setVisible(true);
    }
}
