package main;

import gui.VentanaPrincipal;
import javax.swing.SwingUtilities;

/*
 * Clase principal del programa.
 * Desde aqui se lanza la aplicacion.
 */
public class Main {

    public static void main(String[] args) {
        // SwingUtilities.invokeLater garantiza que la ventana se cree
        // en el hilo de eventos de Swing, que es la forma correcta
        // de iniciar interfaces graficas en Java.
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}