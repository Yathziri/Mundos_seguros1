
package mundosseguros;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends javax.swing.JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContra;
    private JButton btnEntrar;

    public Login() {
        initComponents();
        setTitle("Inicio de Sesión");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Inicio de sesión");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setBounds(120, 20, 200, 30);
        add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 70, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 70, 180, 25);
        add(txtUsuario);

        JLabel lblContra = new JLabel("Contraseña:");
        lblContra.setBounds(50, 110, 100, 25);
        add(lblContra);

        txtContra = new JPasswordField();
        txtContra.setBounds(150, 110, 180, 25);
        add(txtContra);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(Color.decode("#8B0000")); // color rojo oscuro
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setBounds(150, 150, 100, 30);
        add(btnEntrar);

        
        
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            
                
            }
        });
    }
    private void login() {
        String usuario = txtUsuario.getText();
        String contra = new String(txtContra.getPassword());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mundos_seguros", "root", "");
            PreparedStatement ps = conexion.prepareStatement(
                "SELECT * FROM usuario WHERE Usuario=? AND Contra=?");
            ps.setString(1, usuario);
            ps.setString(2, contra);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso. Bienvenido " + rs.getString("Nombre"));
                // Aquí puedes abrir una nueva ventana o menú principal
                Menú ventanaMenú = new Menú(); // Crea una nueva instancia
            ventanaMenú.setVisible(true); 
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.");
            }

            conexion.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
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

    public static void main(String args[]) {
         new Login().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
