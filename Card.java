import java.awt.Color;

/**
 * ABSTRACT CLASS: kerangka umum semua kartu.
 * - Mengimplementasikan interface Flippable (sudah diisi logikanya di sini).
 * - Punya method abstract yang WAJIB diisi oleh setiap subclass.
 * - Tidak bisa dibuat objeknya langsung: new Card("A") akan error.
 */
public abstract class Card implements Flippable {

    protected final String value;   // nilai kartu, dipakai untuk mencocokkan pasangan
    private boolean faceUp = false; // encapsulation: field private, akses lewat method
    private boolean matched = false;

    public Card(String value) {
        this.value = value;
    }

    // ---- Method abstract: tiap jenis kartu punya cara sendiri (POLYMORPHISM) ----
    public abstract String getFace();      // tulisan yang tampil saat kartu terbuka
    public abstract Color getColor();      // warna kartu saat terbuka
    public abstract String getTypeName();  // nama jenis kartu

    // ---- Implementasi interface Flippable ----
    @Override
    public void flipUp() {
        faceUp = true;
    }

    @Override
    public void flipDown() {
        faceUp = false;
    }

    @Override
    public boolean isFaceUp() {
        return faceUp;
    }

    // ---- Method konkret yang diwariskan ke semua subclass ----
    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    /** Dua kartu cocok jika jenisnya sama dan nilainya sama. */
    public boolean matches(Card other) {
        return this.getClass() == other.getClass() && this.value.equals(other.value);
    }

    @Override
    public String toString() {
        return getTypeName() + "(" + value + ")";
    }
}
