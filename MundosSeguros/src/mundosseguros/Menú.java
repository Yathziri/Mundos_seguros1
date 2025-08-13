
package mundosseguros;

import java.awt.Color;

public class Menú extends javax.swing.JFrame {

    public Menú() {
        initComponents();
        this.getContentPane().setBackground(new Color(0xF0EBDB));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        BtnEliminar = new javax.swing.JButton();
        BtnAddContact = new javax.swing.JButton();
        Calendario = new javax.swing.JButton();
        AddAdmin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI Semilight", 1, 48)); // NOI18N
        jLabel2.setText("¿Qué deseas hacer hoy?");

        BtnEliminar.setBackground(new java.awt.Color(149, 25, 21));
        BtnEliminar.setFont(new java.awt.Font("Segoe UI Semilight", 0, 24)); // NOI18N
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setText("Eliminar Contacto");
        BtnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnEliminarMouseClicked(evt);
            }
        });
        BtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarActionPerformed(evt);
            }
        });

        BtnAddContact.setBackground(new java.awt.Color(149, 25, 21));
        BtnAddContact.setFont(new java.awt.Font("Segoe UI Semilight", 0, 24)); // NOI18N
        BtnAddContact.setForeground(new java.awt.Color(255, 255, 255));
        BtnAddContact.setText("Agregar Contacto");
        BtnAddContact.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnAddContactMouseClicked(evt);
            }
        });
        BtnAddContact.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAddContactActionPerformed(evt);
            }
        });

        Calendario.setBackground(new java.awt.Color(149, 25, 21));
        Calendario.setFont(new java.awt.Font("Segoe UI Semilight", 0, 24)); // NOI18N
        Calendario.setForeground(new java.awt.Color(255, 255, 255));
        Calendario.setText("Visualizar Calendario");
        Calendario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CalendarioMouseClicked(evt);
            }
        });
        Calendario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalendarioActionPerformed(evt);
            }
        });

        AddAdmin.setBackground(new java.awt.Color(149, 25, 21));
        AddAdmin.setFont(new java.awt.Font("Segoe UI Semilight", 0, 24)); // NOI18N
        AddAdmin.setForeground(new java.awt.Color(255, 255, 255));
        AddAdmin.setText("Agregar Administrador");
        AddAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AddAdminMouseClicked(evt);
            }
        });
        AddAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddAdminActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(137, 137, 137)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BtnEliminar)
                            .addComponent(AddAdmin)
                            .addComponent(BtnAddContact)
                            .addComponent(Calendario))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnEliminar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnAddContact)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Calendario)
                .addGap(18, 18, 18)
                .addComponent(AddAdmin)
                .addContainerGap(79, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseClicked
        // TODO add your handling code here:
        EliminarCliente ventanaEliminarCLiente = new EliminarCliente(); // Crea una nueva instancia
        ventanaEliminarCLiente.setVisible(true);  // Muestra la nueva ventana
        this.dispose();

    }//GEN-LAST:event_BtnEliminarMouseClicked

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnAddContactMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAddContactMouseClicked
    Nuevo ventanaNuevo = new Nuevo(); // Crea una nueva instancia
    ventanaNuevo.setVisible(true);  // Muestra la nueva ventana
    this.dispose();          // TODO add your handling code here:
    }//GEN-LAST:event_BtnAddContactMouseClicked

    private void BtnAddContactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAddContactActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAddContactActionPerformed

    private void CalendarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CalendarioMouseClicked
        // TODO add your handling code here:
        Calendarius ventanaCalendarius = new Calendarius(); // Crea una nueva instancia
        ventanaCalendarius.setVisible(true);  // Muestra la nueva ventana
        this.dispose();  
    }//GEN-LAST:event_CalendarioMouseClicked

    private void CalendarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalendarioActionPerformed

    }//GEN-LAST:event_CalendarioActionPerformed

    private void AddAdminMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AddAdminMouseClicked
        // TODO add your handling code here:
                usuario ventanausuario = new usuario(); // Crea una nueva instancia
        ventanausuario.setVisible(true);  // Muestra la nueva ventana
        this.dispose();  
    }//GEN-LAST:event_AddAdminMouseClicked

    private void AddAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddAdminActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AddAdminActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menú().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddAdmin;
    private javax.swing.JButton BtnAddContact;
    private javax.swing.JButton BtnEliminar;
    private javax.swing.JButton Calendario;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
