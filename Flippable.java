/**
 * INTERFACE: kontrak untuk semua objek yang bisa dibalik (dibuka/ditutup).
 * Interface hanya berisi "apa yang harus bisa dilakukan", bukan "bagaimana caranya".
 */
public interface Flippable {
    void flipUp();      // buka kartu (hadap atas)
    void flipDown();    // tutup kartu (hadap bawah)
    boolean isFaceUp(); // cek apakah kartu sedang terbuka
}
