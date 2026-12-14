import java.awt.Color;

/** INHERITANCE: LetterCard mewarisi Card. Kartu huruf, berwarna kuning. */
public class LetterCard extends Card {

    public LetterCard(String value) {
        super(value); // memanggil constructor induk
    }

    @Override
    public String getFace() {
        return value.toUpperCase();
    }

    @Override
    public Color getColor() {
        return new Color(255, 235, 150); // kuning
    }

    @Override
    public String getTypeName() {
        return "Huruf";
    }
}
