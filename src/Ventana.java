import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Ventana extends JFrame {

    // --- Componentes ---
    private JPanel mainPanel;
    private JTextField textField1; // ID
    private JTextField textField2; // Nombre
    private JComboBox<String> comboBox1; // Poder
    private JTextField textField3; // Misión
    private JSpinner spinner1;     // Dificultad
    private JTextField textField4; // Pago

    private JButton button1; // Registrar
    private JButton button2; // Modificar
    private JButton button3; // Limpiar

    private JTable tblHeroes;

    // --- Lógica ---
    private GestionHeroes gestion;
    private DefaultTableModel modeloTabla;

    public Ventana() {
        setTitle("Sistema de Gestión - Liga de la Justicia");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null); // Centrar ventana

        gestion = new GestionHeroes();

        cargarPoderes();
        configurarTabla(); // Aquí configuramos las columnas

        // --- Eventos ---
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionRegistrar();
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionModificar();
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });
    }

    private void cargarPoderes() {
        if (comboBox1.getItemCount() == 0) {
            comboBox1.addItem("Super Fuerza");
            comboBox1.addItem("Velocidad");
            comboBox1.addItem("Tecnología");
            comboBox1.addItem("Magia");
            comboBox1.addItem("Vuelo");
            comboBox1.addItem("Artes Marciales");
        }
    }

    // --- CORRECCIÓN 1: Agregar "Misión" a los títulos ---
    private void configurarTabla() {
        String[] titulos = {
                "ID",
                "Nombre",
                "Superpoder",
                "Misión",        // <--- NUEVA COLUMNA
                "Dificultad",
                "Pago Mes",
                "Aporte Fondo",
                "Impuesto",
                "Pago Neto"
        };

        modeloTabla = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblHeroes.setModel(modeloTabla);
    }

    // --- CORRECCIÓN 2: Agregar el dato de la misión a la fila ---
    private void actualizarTabla() {
        modeloTabla.setRowCount(0); // Limpiar tabla

        ArrayList<Heroe> lista = gestion.getListaHeroes();

        for (Heroe h : lista) {
            // Aumentamos el tamaño del arreglo a 9
            Object[] fila = new Object[9];

            fila[0] = h.getId();
            fila[1] = h.getNombre();
            fila[2] = h.getSuperpoder();
            fila[3] = h.getMision();           // <--- AQUÍ MOSTRAMOS LA MISIÓN
            fila[4] = h.getNivelDificultad();
            fila[5] = String.format("$ %.2f", h.getPagoMensual());
            fila[6] = String.format("$ %.2f", h.calcularAporteFondo());
            fila[7] = String.format("$ %.2f", h.calcularImpuestoAnual());
            fila[8] = String.format("$ %.2f", h.calcularPagoNetoMensual());

            modeloTabla.addRow(fila);
        }
    }

    private void accionRegistrar() {
        try {
            String id = textField1.getText();
            String nombre = textField2.getText();
            String poder = (String) comboBox1.getSelectedItem();
            String mision = textField3.getText();

            // Validación rápida para ID, Nombre y Misión
            if (id.isEmpty() || nombre.isEmpty() || mision.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID, Nombre y Misión son obligatorios.");
                return;
            }

            int dificultad = (Integer) spinner1.getValue();
            double pago = Double.parseDouble(textField4.getText());

            Heroe nuevoHeroe = new Heroe(id, nombre, poder, mision, dificultad, pago);

            if (gestion.registrarHeroe(nuevoHeroe)) {
                JOptionPane.showMessageDialog(this, "Héroe registrado con éxito.");
                actualizarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error: El ID ya existe.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en el pago: Ingrese un número válido.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error: " + ex.getMessage());
        }
    }

    private void accionModificar() {
        try {
            String id = textField1.getText();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el ID del héroe a modificar.");
                return;
            }

            String nombre = textField2.getText();
            String poder = (String) comboBox1.getSelectedItem();
            String mision = textField3.getText();
            int dificultad = (Integer) spinner1.getValue();
            double pago = Double.parseDouble(textField4.getText());

            if (gestion.modificarHeroe(id, nombre, poder, mision, dificultad, pago)) {
                JOptionPane.showMessageDialog(this, "Héroe modificado correctamente.");
                actualizarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró un héroe con ese ID.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique que el pago sea un número.");
        }
    }

    private void limpiarFormulario() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        textField4.setText("");
        spinner1.setValue(0);
        if(comboBox1.getItemCount() > 0) comboBox1.setSelectedIndex(0);

        textField1.requestFocus();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { e.printStackTrace(); }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Ventana().setVisible(true);
            }
        });
    }
}