package games.plinko;

import javax.swing.SwingUtilities;
import menu.CasinoFrame;

public class PlinkoPreview {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Launch the casino window
            CasinoFrame frame = new CasinoFrame();
        });
    }
}