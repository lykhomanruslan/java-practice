package main;

/* Camp items */
public enum Item {

    EMPTY("."),
    TENT("T"),
    SURVIVOR("S"),
    FIRE("F"),
    WATER("W"),
    ALIEN("A"),
    MAGIC("M");

    private final String symbol;

    /* Set symbol */
    Item(String symbol) {
        this.symbol = symbol;
    }

    /* Get symbol */
    public String getSymbol() {
        return symbol;
    }
}

