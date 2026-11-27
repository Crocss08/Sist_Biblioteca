
package proyectofinal;

public class Catalogo extends javax.swing.JPanel {

    public Catalogo() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        tblMateriales = new javax.swing.JScrollPane();
        tblCatalogo = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cmbTipoCatalogo = new javax.swing.JComboBox<>();
        btnVerTodo = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JToggleButton();
        btnSalirSistema1 = new javax.swing.JToggleButton();

        jPasswordField1.setText("jPasswordField1");

        setBackground(new java.awt.Color(255, 255, 255));

        tblMateriales.setForeground(new java.awt.Color(255, 51, 51));

        tblCatalogo.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0)));
        tblCatalogo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Código", "Título", "Autor", "Año", "Tipo", "Disponible"
            }
        ));
        tblMateriales.setViewportView(tblCatalogo);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(0, 51, 51));
        lblTitulo.setText("CATÁLOGO");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 51));
        jLabel1.setText("Buscar por título o autor: ");

        cmbTipoCatalogo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Libro", "Revista", "Tesis" }));
        cmbTipoCatalogo.addActionListener(this::cmbTipoCatalogoActionPerformed);

        btnVerTodo.setBackground(new java.awt.Color(102, 51, 0));
        btnVerTodo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnVerTodo.setForeground(new java.awt.Color(255, 255, 255));
        btnVerTodo.setText("Ver todo");
        btnVerTodo.addActionListener(this::btnVerTodoActionPerformed);

        btnBuscar.setBackground(new java.awt.Color(0, 51, 51));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnCerrarSesion.setBackground(new java.awt.Color(255, 0, 0));
        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrarSesion.setText("Cerrar Sesión");

        btnSalirSistema1.setBackground(new java.awt.Color(153, 102, 0));
        btnSalirSistema1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSalirSistema1.setForeground(new java.awt.Color(255, 255, 255));
        btnSalirSistema1.setText("Salir del Sist.");
        btnSalirSistema1.addActionListener(this::btnSalirSistema1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnSalirSistema1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCerrarSesion)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 28, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tblMateriales, javax.swing.GroupLayout.PREFERRED_SIZE, 504, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(jLabel1)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cmbTipoCatalogo, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(btnVerTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(42, 42, 42))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lblTitulo)
                                .addGap(245, 245, 245))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCerrarSesion)
                    .addComponent(btnSalirSistema1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipoCatalogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVerTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(tblMateriales, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents
private MaterialDAO dao = new MaterialDAO();

public void cargar() {
    btnVerTodoActionPerformed(null);
}

private void llenarTabla(java.util.List<Material> lista) {
    javax.swing.table.DefaultTableModel modelo =
        (javax.swing.table.DefaultTableModel) tblCatalogo.getModel();
    modelo.setRowCount(0);
    for (Material m : lista) {
        modelo.addRow(new Object[]{
            m.getCodigo(), m.getTitulo(), m.getAutor(), m.getAnio(),
            m.getTipo(), m.estaDisponible() ? "Sí" : "No"
        });
    }
}
    private void cmbTipoCatalogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoCatalogoActionPerformed
    btnBuscarActionPerformed(evt);    }//GEN-LAST:event_cmbTipoCatalogoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
    String texto = txtBuscar.getText().trim();
    String tipo = cmbTipoCatalogo.getSelectedItem().toString();
    llenarTabla(dao.buscarCatalogo(texto, tipo));    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVerTodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerTodoActionPerformed
    txtBuscar.setText("");
    cmbTipoCatalogo.setSelectedIndex(0);
    llenarTabla(dao.buscarCatalogo("", "Todos"));    }//GEN-LAST:event_btnVerTodoActionPerformed

    private void btnSalirSistema1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirSistema1ActionPerformed
    java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(this);
    if (ventana instanceof Principal) {
        ((Principal) ventana).salirDelSistema();
    }    }//GEN-LAST:event_btnSalirSistema1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JToggleButton btnCerrarSesion;
    private javax.swing.JToggleButton btnSalirSistema1;
    private javax.swing.JButton btnVerTodo;
    private javax.swing.JComboBox<String> cmbTipoCatalogo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblCatalogo;
    private javax.swing.JScrollPane tblMateriales;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
