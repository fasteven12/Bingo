
import java.util.Random;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Clase que representa una tabla de Bingo de un jugador.
// Contiene números aleatorios y permite verificar Binguito o Bingo.
public class Tabla {

    // Matriz que representa la tabla del jugador (5x5)
    int[][] tabla = new int[5][5];

    // Generador de números aleatorios
    Random r = new Random();

    // Constructor que genera una tabla con números aleatorios
    // y establece la casilla central como casilla libre
    public Tabla() {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                tabla[i][j] = r.nextInt(75) + 1;
            }
        }

        tabla[2][2] = 0;
    }

    // Muestra la tabla del jugador en una JTable.
    // Marca con "*" los números que ya han salido
    // y la casilla central libre.
    public void mostrar(JTable t) {

        String[][] m = new String[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                int numero = tabla[i][j];

                if (numero == 0) {
                    m[i][j] = "*"; // casilla libre
                } else if (Cantor.verificarSacada(numero)) {
                    m[i][j] = numero + "*";
                } else {
                    m[i][j] = String.valueOf(numero);
                }
            }
        }

        String[] encabezados = { "B", "I", "N", "G", "O" };

        DefaultTableModel modelo = new DefaultTableModel(m, encabezados);

        t.setModel(modelo);
    }

    // Verifica si toda la tabla está marcada.
    // Si todos los números han salido se declara BINGO.
    public boolean verificarBingo() {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (tabla[i][j] != 0 && !Cantor.verificarSacada(tabla[i][j])) {
                    return false;
                }

            }
        }

        return true;
    }

    // Verifica si el jugador completó una fila o columna.
    // Si ocurre se declara BINGUITO.
    public boolean verificarBinguito() {

        // VERIFICAR FILAS
        for (int i = 0; i < 5; i++) {

            boolean filaCompleta = true;

            for (int j = 0; j < 5; j++) {

                if (tabla[i][j] != 0 && !Cantor.verificarSacada(tabla[i][j])) {
                    filaCompleta = false;
                    break;
                }
            }

            if (filaCompleta)
                return true;
        }

        // VERIFICAR COLUMNAS
        for (int j = 0; j < 5; j++) {

            boolean columnaCompleta = true;

            for (int i = 0; i < 5; i++) {

                if (tabla[i][j] != 0 && !Cantor.verificarSacada(tabla[i][j])) {
                    columnaCompleta = false;
                    break;
                }
            }

            if (columnaCompleta)
                return true;
        }

        return false;
    }
}
