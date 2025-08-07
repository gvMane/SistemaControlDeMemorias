package vistas;

public class SistemaCM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            menuPrincipal vista = new menuPrincipal(); 
            vista.setVisible(true);
        });
    }
    
}
