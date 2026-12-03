package memorygame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Ndërfaqja Swing e lojës.
 */
public final class MemoryGameFrame extends JFrame implements GameController.Listener {
    private static final Color CARD_BACK = new Color(42, 75, 120);
    private static final Color CARD_FRONT = new Color(232, 240, 250);
    private final JButton[] cardButtons;
    private final JLabel movesLabel = new JLabel();
    private final JLabel pairsLabel = new JLabel();
    private final JLabel statusLabel = new JLabel("Gjeni të gjitha çiftet!", SwingConstants.CENTER);
    private final GameController controller;

    public MemoryGameFrame() {
        super("Memory Game - Loja e Kujtesës");
        controller = new GameController(4, 4, this);
        cardButtons = new JButton[controller.getBoard().size()];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(createHeader(), BorderLayout.NORTH);
        add(createBoardPanel(), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        controller.startNewGame();
        setMinimumSize(new Dimension(420, 500));
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(10, 10));
        JPanel statistics = new JPanel();
        statistics.add(movesLabel);
        statistics.add(new JLabel("   "));
        statistics.add(pairsLabel);
        JButton newGameButton = new JButton("Lojë e re");
        newGameButton.addActionListener(event -> controller.startNewGame());
        header.add(statistics, BorderLayout.WEST);
        header.add(newGameButton, BorderLayout.EAST);
        return header;
    }

    private JPanel createBoardPanel() {
        JPanel boardPanel = new JPanel(new GridLayout(4, 4, 8, 8));
        for (int i = 0; i < cardButtons.length; i++) {
            final int index = i;
            JButton button = new JButton();
            button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
            button.setMargin(new Insets(4, 4, 4, 4));
            button.setFocusable(true);
            button.addActionListener(event -> controller.selectCard(index));
            cardButtons[i] = button;
            boardPanel.add(button);
        }
        return boardPanel;
    }

    @Override
    public void stateChanged() {
        Board board = controller.getBoard();
        statusLabel.setText("Gjeni të gjitha çiftet!");
        movesLabel.setText("Lëvizje: " + controller.getMoves());
        pairsLabel.setText("Çifte: " + controller.getPairsFound() + "/" + controller.getTotalPairs());
        for (int i = 0; i < cardButtons.length; i++) {
            Card card = board.getCard(i);
            JButton button = cardButtons[i];
            button.setText(card.isRevealed() ? card.getSymbol() : "?");
            button.setForeground(card.isRevealed() ? new Color(25, 55, 95) : Color.WHITE);
            button.setBackground(card.isRevealed() ? CARD_FRONT : CARD_BACK);
            button.setEnabled(!card.isMatched() && !controller.isWaitingForHide());
            if (card.isMatched()) {
                button.setBackground(new Color(178, 225, 180));
                button.setEnabled(false);
            }
        }
    }

    @Override
    public void gameWon() {
        statusLabel.setText("Urime! E përfunduat lojën me " + controller.getMoves() + " lëvizje.");
    }
}
