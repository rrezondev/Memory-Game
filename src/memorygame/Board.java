package memorygame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mban kartat dhe krijon çiftet e fshehura të tabelës.
 */
public final class Board {
    private final List<Card> cards;
    private final int columns;

    public Board(int rows, int columns) {
        if (rows <= 0 || columns <= 0 || (rows * columns) % 2 != 0) {
            throw new IllegalArgumentException("Tabela duhet të ketë numër çift kartash.");
        }

        this.columns = columns;
        this.cards = createCards(rows * columns);
        Collections.shuffle(this.cards);
    }

    private List<Card> createCards(int cardCount) {
        String[] symbols = {
            "1", "2", "3", "4", "5", "6", "7", "8",
            "9", "A", "B", "C", "D", "E", "F", "G"
        };
        List<Card> result = new ArrayList<Card>(cardCount);
        for (int i = 0; i < cardCount / 2; i++) {
            result.add(new Card(i * 2, symbols[i]));
            result.add(new Card(i * 2 + 1, symbols[i]));
        }
        return result;
    }

    public int size() {
        return cards.size();
    }

    public int getColumns() {
        return columns;
    }

    public Card getCard(int index) {
        return cards.get(index);
    }

    public boolean allMatched() {
        for (Card card : cards) {
            if (!card.isMatched()) {
                return false;
            }
        }
        return true;
    }
}
