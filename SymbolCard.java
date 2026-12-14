import java.awt.Color;

/** INHERITANCE: SymbolCard mewarisi Card. Kartu simbol, berwarna ungu muda. */
public class SymbolCard extends Card {

    public SymbolCard(String value) {
        super(value);
    }

    @Override
    public String getFace() {
        return value;
    }

    @Override
    public Color getColor() {
        return new Color(205, 185, 255); // ungu muda
    }

    @Override
    public String getTypeName() {
        return "Simbol";
    }
}
