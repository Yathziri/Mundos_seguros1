package mundosseguros;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;
import java.util.*;
import java.util.List;
import java.sql.DriverManager;

public class Calendarius extends javax.swing.JFrame {
    private JTable tabla;
    private String[] columnas = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};
    private Object[][] datos;
    private Calendar calendario;
    private List<Integer> diasEnRojo = new ArrayList<>();


    public Calendarius() {
        initComponents();
        setTitle("Calendario de Pagos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        calendario = Calendar.getInstance();
        
        JPanel panelBotones = new JPanel();
        JButton btnAnterior = new JButton("< Mes Anterior");
        JButton btnSiguiente = new JButton("Mes Siguiente >");
        JLabel lblMes = new JLabel("", JLabel.CENTER);
        lblMes.setFont(new Font("Arial", Font.BOLD, 18));
JButton btnRegresar = new JButton("Regresar");
btnRegresar.setBackground(Color.decode("#8B0000"));
btnRegresar.setForeground(Color.WHITE);
btnRegresar.setFocusPainted(false);

        panelBotones.add(btnAnterior);
        panelBotones.add(lblMes);
        panelBotones.add(btnSiguiente);
        panelBotones.add(btnRegresar);
        
        add(panelBotones, BorderLayout.NORTH);
        
        tabla = new JTable();
        tabla.setRowHeight(50);
        tabla.setEnabled(false);
        
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);
        
        btnAnterior.addActionListener(e -> {
            calendario.add(Calendar.MONTH, -1);
            actualizarCalendario(lblMes);
        });
        btnSiguiente.addActionListener(e -> {
            calendario.add(Calendar.MONTH, 1);
            actualizarCalendario(lblMes);
        });
        btnRegresar.addActionListener(e -> {
            Menú ventanaMenú = new Menú(); // Crea una nueva instancia
    ventanaMenú.setVisible(true);  // Muestra la nueva ventana
    this.dispose();  
        });
        
        
        

        // Inicializar calendario
        actualizarCalendario(lblMes);
        setLocationRelativeTo(null);
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void actualizarCalendario(JLabel lblMes) {
        diasEnRojo.clear();
        cargarFechasDesdeBD();
        generarCalendario();
        lblMes.setText(calendario.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault())
                + " " + calendario.get(Calendar.YEAR));

         tabla.setModel(new javax.swing.table.DefaultTableModel(datos, columnas));
tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int col) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                setHorizontalAlignment(CENTER);
                c.setBackground(Color.WHITE);
                if (value != null && diasEnRojo.contains(Integer.parseInt(value.toString()))) {
                    c.setForeground(Color.RED);
                } else {
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        });
    }
    private void generarCalendario() {
        calendario.set(Calendar.DAY_OF_MONTH, 1);
        int diaInicio = calendario.get(Calendar.DAY_OF_WEEK) - 2;
        if (diaInicio < 0) diaInicio = 6;

        int diasMes = calendario.getActualMaximum(Calendar.DAY_OF_MONTH);
        datos = new Object[6][7];

        int fila = 0, columna = diaInicio;
        for (int dia = 1; dia <= diasMes; dia++) {
            datos[fila][columna] = dia;
            columna++;
            if (columna == 7) {
                columna = 0;
                fila++;
            }
        }
    }
    private void cargarFechasDesdeBD() {
        String url = "jdbc:mysql://localhost:3306/mundos_seguros";
        String usuario = "root"; // Cambiar si es necesario
        String contraseña = ""; // Cambiar si es necesario

        int mesActual = calendario.get(Calendar.MONTH) + 1; // Mes actual (1-12)
        int anioActual = calendario.get(Calendar.YEAR);

        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT Fecha_de_pago FROM poliza")) {

            while (rs.next()) {
                String fecha = rs.getString("Fecha_de_pago");
                String[] partes = fecha.split("-");
                int anio = Integer.parseInt(partes[0]);
                int mes = Integer.parseInt(partes[1]);
                int dia = Integer.parseInt(partes[2]);

                if (anio == anioActual && mes == mesActual) {
                    diasEnRojo.add(dia);
                }
            }
            } catch (SQLException e) {
            e.printStackTrace();
        }
       
    }


    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Calendarius().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
