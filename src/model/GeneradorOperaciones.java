package model;

import java.util.*;


public class GeneradorOperaciones {
    private Random random = new Random();

    public List<String> generarCartas(int cantidad) {
        List<String> cartas = new ArrayList<>();

        for (int i = 0; i < cantidad / 2; i++) {
            String operacion = generarOperacion(cantidad);
            int resultado = evaluarOperacion(operacion);

            cartas.add(operacion);
            cartas.add(String.valueOf(resultado));
        }
        Collections.shuffle(cartas);
        System.out.println(cartas);
        return cartas;
    }

    private String generarOperacion(int cantidad) {
        int a = random.nextInt(cantidad / 2) + 1;
        int b = random.nextInt(cantidad / 2) + 1;
        String[] ops = {"+", "-", "x"};
        String operador = ops[random.nextInt(ops.length)];
        return a + " " + operador + " " + b;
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
