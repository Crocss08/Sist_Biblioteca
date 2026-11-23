/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package proyectofinal;

/**
 *
 * @author LENOVO
 */
public class Principal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Principal.class.getName());

    /**
     * Creates new form Principal
     */
    public Principal() {
       initComponents();
       autenticacion1.setPrincipal(this);
       bloquearPestanas();
    }
    
    private void bloquearPestanas() {
    for (int i = 0; i < tabPrincipal.getTabCount(); i++) {
        tabPrincipal.setEnabledAt(i, false);
    }
    habilitar(autenticacion1, true);
    tabPrincipal.setSelectedComponent(autenticacion1);
}

private void habilitar(java.awt.Component panel, boolean estado) {
    int i = tabPrincipal.indexOfComponent(panel);
    if (i >= 0) {
        tabPrincipal.setEnabledAt(i, estado);
    }
}

public void iniciarSesion(String rol, String nombre) {
    habilitar(catalogo2, true);                      // Catálogo: todos
    habilitar(prestamos1, true);                     // Préstamo: todos
    if (rol.equals("Administrador")) {
        habilitar(biblioteca1, true);                // Biblioteca: solo administrador
    }
    catalogo2.cargar();
    tabPrincipal.setSelectedComponent(catalogo2);
    setTitle("Biblioteca TECSUP - " + nombre + " (" + rol + ")");
    javax.swing.JOptionPane.showMessageDialog(this, "Bienvenido/a, " + nombre + ".");

}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        autenticacion1 = new proyectofinal.Autenticacion();
        prestamos1 = new proyectofinal.Prestamos();
        catalogo2 = new proyectofinal.Catalogo();
        biblioteca1 = new proyectofinal.Biblioteca();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabPrincipal.addTab("Autenticación", autenticacion1);
        tabPrincipal.addTab("Préstamo", prestamos1);
        tabPrincipal.addTab("Catálogo", catalogo2);
        tabPrincipal.addTab("Bibloteca", biblioteca1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 595, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Principal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private proyectofinal.Autenticacion autenticacion1;
    private proyectofinal.Biblioteca biblioteca1;
    private proyectofinal.Catalogo catalogo2;
    private proyectofinal.Prestamos prestamos1;
    private javax.swing.JTabbedPane tabPrincipal;
    // End of variables declaration//GEN-END:variables

}

