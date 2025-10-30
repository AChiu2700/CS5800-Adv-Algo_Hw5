package flyweight;

public class Character{
    private final char symbol;
    private final CharacterProperty property;

    public Character(char symbol, CharacterProperty property) {
        this.symbol = symbol;
        this.property = property;
    }

    public void display() {
        System.out.println(symbol + " --> " + property.toString());
    }

    public char getSymbol() { return symbol; }
    public CharacterProperty getProperty() { return property; }

    @Override
    public String toString() {
        return "Character: '" + symbol + "' with " + property.toString();
    }
}