import javax.swing.*;

public class FrmBingo extends JFrame {

    JTextField txtTotal;
    JButton btnIniciar, btnSacar;
    JComboBox<String> cmbTablas;
    JTable tblBalotas, tblTabla;

    Tabla[] tablas;

    boolean[] binguitoAnunciado;

    public FrmBingo() {

        setSize(700, 500);
        setTitle("Juego de Bingo");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // TOTAL TABLAS
        JLabel lbl = new JLabel("Total Tablas");
        lbl.setBounds(350, 20, 100, 25);
        add(lbl);

        txtTotal = new JTextField("10");
        txtTotal.setBounds(440, 20, 50, 25);
        add(txtTotal);

        // BOTON INICIAR
        btnIniciar = new JButton("Iniciar");
        btnIniciar.setBounds(350, 60, 100, 30);
        add(btnIniciar);

        // BOTON SACAR BALOTA
        btnSacar = new JButton("Sacar Balota");
        btnSacar.setBounds(350, 100, 130, 30);
        add(btnSacar);

        // LABEL TABLA
        JLabel lblTabla = new JLabel("Tabla");
        lblTabla.setBounds(350, 150, 50, 25);
        add(lblTabla);

        // COMBO TABLAS
        cmbTablas = new JComboBox<>();
        cmbTablas.setBounds(400, 150, 120, 25);
        add(cmbTablas);

        // TABLA DE BALOTAS (IZQUIERDA)
        tblBalotas = new JTable();
        JScrollPane sp1 = new JScrollPane(tblBalotas);
        sp1.setBounds(20, 70, 280, 350);
        add(sp1);

        // TABLA DEL JUGADOR (DERECHA)
        tblTabla = new JTable();
        JScrollPane sp2 = new JScrollPane(tblTabla);
        sp2.setBounds(350, 200, 300, 180);
        add(sp2);

        // EVENTOS
        btnIniciar.addActionListener(e -> iniciar());
        btnSacar.addActionListener(e -> sacarBalota());
        cmbTablas.addActionListener(e -> mostrarTabla());
    }

    // Método que inicia el juego.
    // Crea las tablas de los jugadores y reinicia las balotas del cantor.
    private void iniciar() {

        int total = Integer.parseInt(txtTotal.getText());

        tablas = new Tabla[total];
        binguitoAnunciado = new boolean[total];

        cmbTablas.removeAllItems();

        for (int i = 0; i < total; i++) {

            tablas[i] = new Tabla();
            cmbTablas.addItem("Tabla " + (i + 1));
            binguitoAnunciado[i] = false;
        }

        Cantor.iniciar();
        Cantor.mostrarBalotas(tblBalotas);
    }

    // Método que permite sacar una balota aleatoria.
    // Actualiza la tabla de balotas y verifica si alguna tabla logra
    // Binguito (fila o columna) o Bingo (tabla completa).
    private void sacarBalota() {

        Cantor.sacarBalota();

        Cantor.mostrarBalotas(tblBalotas);

        mostrarTabla();

        // VERIFICAR GANADORES
        for (int i = 0; i < tablas.length; i++) {

            if (tablas[i].verificarBingo()) {

                JOptionPane.showMessageDialog(this,
                        "BINGO!!! Jugador" + (i + 1) + " gana el juego");

                btnSacar.setEnabled(false);
                return;
            }

            if (tablas[i].verificarBinguito() && !binguitoAnunciado[i]) {

                JOptionPane.showMessageDialog(this,
                        "BINGUITO!!! Jugador" + (i + 1));

                binguitoAnunciado[i] = true;
            }
        }
    }

    // Muestra en pantalla la tabla seleccionada en el ComboBox
    private void mostrarTabla() {

        int pos = cmbTablas.getSelectedIndex();

        if (pos >= 0) {

            tablas[pos].mostrar(tblTabla);
        }
    }
}