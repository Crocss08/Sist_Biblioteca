/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package proyectofinal;

/**
 *
 * @author LENOVO
 */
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

        txtSolicitante.addActionListener(this::txtSolicitanteActionPerformed);

        txtCodigoMaterial.addActionListener(this::txtCodigoMaterialActionPerformed);

        jLabel1.setText("PRESTAMOS");

        btnPrestar.setText("Prestar");
        btnPrestar.addActionListener(this::btnPrestarActionPerformed);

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

        jLabel2.setText("Nombre del solicitante:");

        jLabel3.setText("Codigo del material:");

        lblInfo.setText("\"El préstamo de libros es por 7 dias\"");

        btnDevolver.setText("Devolver");
        btnDevolver.addActionListener(this::btnDevolverActionPerformed);

        btnListarPrestamos.setText("Préstamos");
        btnListarPrestamos.addActionListener(this::btnListarPrestamosActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 76, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCodigoMaterial, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSolicitante, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(105, 105, 105))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(266, 266, 266))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnPrestar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnDevolver, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnListarPrestamos, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(99, 99, 99))))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblInfo)
                .addGap(202, 202, 202))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCodigoMaterial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(lblInfo)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrestar)
                    .addComponent(btnDevolver)
                    .addComponent(btnListarPrestamos))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnDevolver;
    private javax.swing.JToggleButton btnListarPrestamos;
    private javax.swing.JButton btnPrestar;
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
