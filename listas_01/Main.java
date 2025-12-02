import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Lista de nombres
        List<String> nombres = new ArrayList<>();
        nombres.add("Juan");
        nombres.add("Maria");
        nombres.add("Luis");

        System.out.println("Lista de nombres:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        // Matriz 2x2
        int[][] matriz = {
            {1, 2},
            {3, 4}
        };

        System.out.println("\nMatriz 2x2:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
