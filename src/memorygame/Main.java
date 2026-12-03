package memorygame;

import javax.swing.SwingUtilities;

/**
 * Pika hyrëse e aplikacionit.
 */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemoryGameFrame().setVisible(true));
    }
}
