import java.util.Random;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Clase encargada de administrar las balotas del bingo.
// Genera las balotas del 1 al 75, permite sacar una balota
// y verificar si un número ya fue sacado.
public class Cantor {

    // Matriz que contiene todas las balotas del juego (1 al 75)
    static int[][] balotas = new int[5][15];

    // Generador de números aleatorios
    static Random r = new Random();

    // Inicializa todas las balotas del bingo del 1 al 75
    public static void iniciar() {

        int n = 1;

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 15; j++) {

                balotas[i][j] = n++;
            }
        }
    }

    // Saca una balota aleatoria que aún no haya sido utilizada
    // y la marca como eliminada en la matriz
    public static int sacarBalota() {

        int i, j;

        do {

            i = r.nextInt(5);
            j = r.nextInt(15);

        } while (balotas[i][j] == -1);

        int b = balotas[i][j];

        balotas[i][j] = -1;

        return b;
    }

    // Muestra en una JTable el estado actual de las balotas.
    // Si una balota ya salió, se marca con "*".
    public static void mostrarBalotas(JTable tabla) {

        String[] encabezados = { "B", "I", "N", "G", "O" };

        String[][] datos = new String[15][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 15; j++) {

                int numero = balotas[i][j];

                if (numero == -1)
                    datos[j][i] = "*";
                else
                    datos[j][i] = String.valueOf(numero);

            }
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, encabezados);

        tabla.setModel(modelo);
    }

    // Verifica si una balota ya fue sacada del juego
    // Retorna true si el número ya salió
    public static boolean verificarSacada(int numero) {

        for (int i = 0; i < balotas.length; i++) {
            for (int j = 0; j < balotas[i].length; j++) {

                if (balotas[i][j] == numero) {
                    return false;
                }

            }
        }

        return true;
    }

}