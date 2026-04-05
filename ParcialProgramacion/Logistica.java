import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Logistica extends JFrame 
{
    private JTextField txtCodigo, txtCliente, txtPeso, txtDistancia;
    private JComboBox<String> cbTipo;
    private JTable tablaEnvios;
    private DefaultTableModel modeloTabla;
    private ArrayList<Envio> listaEnvios;

    public Logistica() 
    {
        listaEnvios = new ArrayList<>();
        setTitle("Operador Logístico");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlDatos = new JPanel(new GridLayout(5, 2, 5, 5));
        pnlDatos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlDatos.add(new JLabel("Número (Código):"));
        txtCodigo = new JTextField();
        pnlDatos.add(txtCodigo);

        pnlDatos.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        pnlDatos.add(cbTipo);

        pnlDatos.add(new JLabel("Cliente:"));
        txtCliente = new JTextField();
        pnlDatos.add(txtCliente);

        pnlDatos.add(new JLabel("Peso (Kg):"));
        txtPeso = new JTextField();
        pnlDatos.add(txtPeso);

        pnlDatos.add(new JLabel("Distancia (Km):"));
        txtDistancia = new JTextField();
        pnlDatos.add(txtDistancia);

        JPanel pnlBotones = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnRetirar = new JButton("Retirar Envío");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnRetirar);

        String[] col = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        modeloTabla = new DefaultTableModel(col, 0);
        tablaEnvios = new JTable(modeloTabla);

        JPanel pnlNorte = new JPanel(new BorderLayout());
        pnlNorte.add(pnlDatos, BorderLayout.CENTER);
        pnlNorte.add(pnlBotones, BorderLayout.SOUTH);

        add(pnlNorte, BorderLayout.NORTH);
        add(new JScrollPane(tablaEnvios), BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> guardar());
        btnRetirar.addActionListener(e -> retirar());
    }

    private void guardar() 
    {
        try 
        {
            String cod = txtCodigo.getText();
            String cli = txtCliente.getText();
            double p = Double.parseDouble(txtPeso.getText());
            double d = Double.parseDouble(txtDistancia.getText());
            String tipo = (String) cbTipo.getSelectedItem();

            Envio obj;
            if (tipo.equals("Terrestre")) obj = new Terrestre(cod, cli, p, d);
            else if (tipo.equals("Aéreo")) obj = new Aereo(cod, cli, p, d);
            else obj = new Maritimo(cod, cli, p, d);

            listaEnvios.add(obj);
            modeloTabla.addRow(new Object[]{tipo, cod, cli, p, d, obj.calcularTarifa()});
            limpiar();
        } catch (Exception ex) 
        {
            JOptionPane.showMessageDialog(this, "Error en los datos. Use puntos para decimales.");
        }
    }

    private void retirar() 
    {
        int fila = tablaEnvios.getSelectedRow();
        if (fila >= 0) 
            {
            listaEnvios.remove(fila);
            modeloTabla.removeRow(fila);
        } else 
        {
            JOptionPane.showMessageDialog(this, "Seleccione un envío de la tabla");
        }
    }

    private void limpiar()
    {
        txtCodigo.setText(""); txtCliente.setText("");
        txtPeso.setText(""); txtDistancia.setText("");
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> new Logistica().setVisible(true));
    }
}