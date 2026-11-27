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
    habilitar(autenticacion1, false);   // la pestaña de login queda desactivada
    setTitle("Biblioteca TECSUP - " + nombre + " (" + rol + ")");
    javax.swing.JOptionPane.showMessageDialog(this, "Bienvenido/a, " + nombre + ".");

}
public void cerrarSesion() {
    int r = javax.swing.JOptionPane.showConfirmDialog(this,
        "¿Desea cerrar sesión?", "Cerrar sesión",
        javax.swing.JOptionPane.YES_NO_OPTION);
    if (r == javax.swing.JOptionPane.YES_OPTION) {
        autenticacion1.limpiar();
        setTitle("Biblioteca TECSUP");
        bloquearPestanas();   // vuelve al login y bloquea el resto
    }
}

public void salirDelSistema() {
    int r = javax.swing.JOptionPane.showConfirmDialog(this,
        "¿Seguro que deseas salir de la aplicación?", "Salir",
        javax.swing.JOptionPane.YES_NO_OPTION);
    if (r == javax.swing.JOptionPane.YES_OPTION) {
        System.exit(0);
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        autenticacion1 = new proyectofinal.Autenticacion();
        biblioteca1 = new proyectofinal.Biblioteca();
        catalogo2 = new proyectofinal.Catalogo();
        prestamos1 = new proyectofinal.Prestamos();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        autenticacion1.setBackground(new java.awt.Color(255, 255, 255));
        tabPrincipal.addTab("Autenticación", autenticacion1);

        biblioteca1.setBackground(new java.awt.Color(255, 255, 255));
        biblioteca1.setForeground(new java.awt.Color(255, 255, 255));
        tabPrincipal.addTab("Bibloteca", biblioteca1);
        tabPrincipal.addTab("Catálogo", catalogo2);
        tabPrincipal.addTab("Préstamo", prestamos1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 595, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 607, Short.MAX_VALUE)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
    com.formdev.flatlaf.FlatLaf.setGlobalExtraDefaults(
    java.util.Collections.singletonMap("@accentColor", "#E36414"));
    com.formdev.flatlaf.intellijthemes.FlatCyanLightIJTheme.setup();
    javax.swing.UIManager.put("Button.arc", 999);          // botones tipo píldora
    javax.swing.UIManager.put("Component.arc", 999);       // campos y combos redondeados
    javax.swing.UIManager.put("TextComponent.arc", 999);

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

