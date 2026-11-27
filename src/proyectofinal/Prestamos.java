
package proyectofinal;

public class Prestamos extends javax.swing.JPanel {
    
    private PrestamoDAO dao = new PrestamoDAO();

    public Prestamos() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtSolicitante = new javax.swing.JTextField();
        txtCodigoMaterial = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnPrestar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPrestamos = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        btnDevolver = new javax.swing.JToggleButton();
        btnListarPrestamos = new javax.swing.JToggleButton();
        btnCerrarSesion1 = new javax.swing.JToggleButton();
        btnSalirSistema = new javax.swing.JToggleButton();

        setBackground(new java.awt.Color(255, 255, 255));

        txtSolicitante.addActionListener(this::txtSolicitanteActionPerformed);

        txtCodigoMaterial.addActionListener(this::txtCodigoMaterialActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 51));
        jLabel1.setText("PRESTAMOS");

        btnPrestar.setBackground(new java.awt.Color(0, 102, 102));
        btnPrestar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPrestar.setForeground(new java.awt.Color(255, 255, 255));
        btnPrestar.setText("Prestar");
        btnPrestar.addActionListener(this::btnPrestarActionPerformed);

        tblPrestamos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 51), new java.awt.Color(255, 255, 51), new java.awt.Color(255, 255, 51), new java.awt.Color(255, 255, 51)));
        tblPrestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Material", "Solicitante", "Fecha", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblPrestamos);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 51, 51));
        jLabel2.setText("Nombre del solicitante:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 51, 51));
        jLabel3.setText("Codigo del material:");

        lblInfo.setForeground(new java.awt.Color(51, 0, 0));
        lblInfo.setText("\"El préstamo de libros es por 7 dias\"");

        btnDevolver.setBackground(new java.awt.Color(102, 51, 0));
        btnDevolver.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDevolver.setForeground(new java.awt.Color(255, 255, 255));
        btnDevolver.setText("Devolver");
        btnDevolver.addActionListener(this::btnDevolverActionPerformed);

        btnListarPrestamos.setBackground(new java.awt.Color(0, 51, 51));
        btnListarPrestamos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnListarPrestamos.setForeground(new java.awt.Color(255, 255, 255));
        btnListarPrestamos.setText("Préstamos");
        btnListarPrestamos.addActionListener(this::btnListarPrestamosActionPerformed);

        btnCerrarSesion1.setBackground(new java.awt.Color(255, 0, 0));
        btnCerrarSesion1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion1.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrarSesion1.setText("Cerrar Sesión");
        btnCerrarSesion1.addActionListener(this::btnCerrarSesion1ActionPerformed);

        btnSalirSistema.setBackground(new java.awt.Color(153, 102, 0));
        btnSalirSistema.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSalirSistema.setForeground(new java.awt.Color(255, 255, 255));
        btnSalirSistema.setText("Salir del Sist.");
        btnSalirSistema.addActionListener(this::btnSalirSistemaActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSolicitante)
                    .addComponent(txtCodigoMaterial, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(120, 120, 120))
            .addGroup(layout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPrestar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(btnListarPrestamos, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(btnSalirSistema)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion1)
                .addGap(26, 26, 26))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(262, 262, 262))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalirSistema)
                    .addComponent(btnCerrarSesion1))
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCodigoMaterial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblInfo)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnListarPrestamos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPrestar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrestarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrestarActionPerformed
    String solicitante = txtSolicitante.getText().trim();
    String texto = txtCodigoMaterial.getText().trim();
    if (solicitante.isEmpty() || texto.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Llene el solicitante y el código del material.");
        return;
    }
    try {
        int codigo = Integer.parseInt(texto);
        String r = dao.prestar(codigo, solicitante);
        switch (r) {
            case "OK":
                javax.swing.JOptionPane.showMessageDialog(this, "Préstamo registrado.");
                txtSolicitante.setText("");
                txtCodigoMaterial.setText("");
                btnListarPrestamosActionPerformed(evt);
                break;
            case "NO_EXISTE":
                javax.swing.JOptionPane.showMessageDialog(this, "No existe un material con ese código.");
                break;
            case "NO_DISPONIBLE":
                javax.swing.JOptionPane.showMessageDialog(this, "El material ya está prestado.");
                break;
            default:
                javax.swing.JOptionPane.showMessageDialog(this, "No se pudo registrar el préstamo.");
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "El código del material debe ser un número.");
    }

    }//GEN-LAST:event_btnPrestarActionPerformed

    private void txtCodigoMaterialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoMaterialActionPerformed
        
    }//GEN-LAST:event_txtCodigoMaterialActionPerformed

    private void txtSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSolicitanteActionPerformed
      
    }//GEN-LAST:event_txtSolicitanteActionPerformed

    private void btnDevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolverActionPerformed
    
    String texto = txtCodigoMaterial.getText().trim();
    if (texto.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Ingrese el código del material a devolver.");
        return;
    }
    try {
        int codigo = Integer.parseInt(texto);
        String r = dao.devolver(codigo);
        if (r.equals("OK")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Material devuelto.");
            txtCodigoMaterial.setText("");
            btnListarPrestamosActionPerformed(evt);
        } else if (r.equals("SIN_PRESTAMO")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ese material no tiene un préstamo activo.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "No se pudo registrar la devolución.");
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "El código del material debe ser un número.");
    }
    }//GEN-LAST:event_btnDevolverActionPerformed

    private void btnListarPrestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarPrestamosActionPerformed
    javax.swing.table.DefaultTableModel modelo =
        (javax.swing.table.DefaultTableModel) tblPrestamos.getModel();
    modelo.setRowCount(0);
    for (Object[] fila : dao.listarPrestamos()) {
        modelo.addRow(fila);
    }    }//GEN-LAST:event_btnListarPrestamosActionPerformed

    private void btnCerrarSesion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesion1ActionPerformed
    java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(this);
    if (ventana instanceof Principal) {
        ((Principal) ventana).cerrarSesion();
    }    }//GEN-LAST:event_btnCerrarSesion1ActionPerformed

    private void btnSalirSistemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirSistemaActionPerformed
    java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(this);
    if (ventana instanceof Principal) {
        ((Principal) ventana).salirDelSistema();
    }    }//GEN-LAST:event_btnSalirSistemaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnCerrarSesion1;
    private javax.swing.JToggleButton btnDevolver;
    private javax.swing.JToggleButton btnListarPrestamos;
    private javax.swing.JButton btnPrestar;
    private javax.swing.JToggleButton btnSalirSistema;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JTable tblPrestamos;
    private javax.swing.JTextField txtCodigoMaterial;
    private javax.swing.JTextField txtSolicitante;
    // End of variables declaration//GEN-END:variables
}
