package main;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class juego {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Arkanoid");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(700, 800);        // tamaño fijo
            ventana.setResizable(false);      // NO permite cambiar tamaño / pantalla completa

            PanelJuego panel = new PanelJuego();
            ventana.add(panel);

            ventana.setLocationRelativeTo(null); // centra la ventana
            ventana.setVisible(true);
        });
    }
}
