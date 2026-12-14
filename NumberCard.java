import java.awt.Color;

/** INHERITANCE: NumberCard mewarisi Card. Kartu angka, berwarna oranye. */
public class NumberCard extends Card {

    public NumberCard(String value) {
        super(value);
    }

    @Override
    public String getFace() {
        return value;
    }

    @Override
    public Color getColor() {
        return new Color(255, 200, 150); // oranye
    }

    @Override
    public String getTypeName() {
        return "Angka";
    }
}
