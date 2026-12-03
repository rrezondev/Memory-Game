package memorygame;

/**
 * Modeli i një karte në lojën e kujtesës.
 */
public final class Card {
    private final int id;
    private final String symbol;
    private boolean revealed;
    private boolean matched;

    public Card(int id, String symbol) {
        this.id = id;
        this.symbol = symbol;
    }

    public int getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isMatched() {
        return matched;
    }

    public void reveal() {
        revealed = true;
    }

    public void hide() {
        if (!matched) {
            revealed = false;
        }
    }

    public void markMatched() {
        matched = true;
        revealed = true;
    }
}
