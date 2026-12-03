package memorygame;

import javax.swing.Timer;

/**
 * Kontrollon gjendjen e lojës dhe nuk lejon zgjedhje të pavlefshme.
 */
public final class GameController {
    public interface Listener {
        void stateChanged();
        void gameWon();
    }

    private static final int HIDE_DELAY_MS = 850;
    private final int rows;
    private final int columns;
    private final Listener listener;
    private Board board;
    private Card firstCard;
    private Card secondCard;
    private int moves;
    private int pairsFound;
    private boolean waitingForHide;

    public GameController(int rows, int columns, Listener listener) {
        this.rows = rows;
        this.columns = columns;
        this.listener = listener;
        board = new Board(rows, columns);
    }

    public void startNewGame() {
        board = new Board(rows, columns);
        firstCard = null;
        secondCard = null;
        moves = 0;
        pairsFound = 0;
        waitingForHide = false;
        listener.stateChanged();
    }

    public void selectCard(final int index) {
        if (waitingForHide || index < 0 || index >= board.size()) {
            return;
        }

        Card selected = board.getCard(index);
        if (selected.isRevealed() || selected.isMatched()) {
            return;
        }

        selected.reveal();
        if (firstCard == null) {
            firstCard = selected;
            listener.stateChanged();
            return;
        }

        secondCard = selected;
        moves++;
        listener.stateChanged();

        if (firstCard.getSymbol().equals(secondCard.getSymbol())) {
            firstCard.markMatched();
            secondCard.markMatched();
            pairsFound++;
            firstCard = null;
            secondCard = null;
            listener.stateChanged();
            if (board.allMatched()) {
                listener.gameWon();
            }
        } else {
            waitingForHide = true;
            final Card cardToHideFirst = firstCard;
            final Card cardToHideSecond = secondCard;
            Timer timer = new Timer(HIDE_DELAY_MS, event -> {
                cardToHideFirst.hide();
                cardToHideSecond.hide();
                firstCard = null;
                secondCard = null;
                waitingForHide = false;
                listener.stateChanged();
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    public Board getBoard() {
        return board;
    }

    public int getMoves() {
        return moves;
    }

    public int getPairsFound() {
        return pairsFound;
    }

    public int getTotalPairs() {
        return board.size() / 2;
    }

    public boolean isWaitingForHide() {
        return waitingForHide;
    }
}
