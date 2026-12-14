import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ADT (Abstract Data Type): Deck = kumpulan kartu dengan operasi yang jelas.
 * Cara penyimpanan (ArrayList) disembunyikan; pengguna class ini hanya
 * memakai operasi: add, get, size, shuffle.
 */
public class Deck {

    private final List<Card> cards = new ArrayList<>(); // tersembunyi (encapsulation)

    // ---- Operasi ADT ----
    public void add(Card card) {
        cards.add(card);
    }

    public Card get(int index) {
        return cards.get(index);
    }

    public int size() {
        return cards.size();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Membuat deck berisi 8 pasang kartu dari 3 jenis berbeda.
     * List-nya bertipe Card, tapi isinya objek LetterCard, NumberCard, SymbolCard.
     */
    public static Deck createDefault() {
        Deck deck = new Deck();

        for (String s : new String[]{"A", "B", "C"}) {
            deck.add(new LetterCard(s));
            deck.add(new LetterCard(s));
        }
        for (String s : new String[]{"1", "2", "3"}) {
            deck.add(new NumberCard(s));
            deck.add(new NumberCard(s));
        }
        for (String s : new String[]{"@", "#"}) {
            deck.add(new SymbolCard(s));
            deck.add(new SymbolCard(s));
        }
        return deck;
    }
}
