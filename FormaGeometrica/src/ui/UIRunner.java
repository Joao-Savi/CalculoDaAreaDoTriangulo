package ui;

import javax.swing.SwingUtilities;

// classe pública que permite que código fora do pacote ui abra a GUI
public class UIRunner {
    public static void abrir() {
        SwingUtilities.invokeLater(() -> new InterfaceGrafica());
    }
}
