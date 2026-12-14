# 🃏 Memory Card (Java OOP)

Game mencocokkan pasangan kartu berbasis **Java Swing**, dibuat untuk menerapkan konsep **Object-Oriented Programming (OOP)**.

## ✨ Fitur

- Papan 4×4 berisi 16 kartu (8 pasang) yang diacak setiap permainan
- Pratinjau seluruh kartu selama 3 detik sebelum permainan dimulai
- Tiga jenis kartu dengan warna berbeda
- Penghitung langkah dan jumlah pasangan yang ditemukan
- Pesan kemenangan dan tombol **Main Ulang**

| Jenis kartu | Nilai         | Warna saat terbuka |
|-------------|---------------|--------------------|
| Huruf       | `A` `B` `C`   | Kuning             |
| Angka       | `1` `2` `3`   | Oranye             |
| Simbol      | `@` `#`       | Ungu muda          |

## 🚀 Cara Menjalankan

**Prasyarat:** JDK 8 atau lebih baru.

```bash
git clone https://github.com/USERNAME/NAMA-REPO.git
cd NAMA-REPO
javac *.java
java MemoryCard
```

## 🎮 Cara Bermain

1. Hafalkan posisi kartu selama pratinjau.
2. Klik dua kartu untuk membukanya.
3. Jika jenis dan nilainya sama, kartu tetap terbuka dan berubah hijau. Jika berbeda, keduanya tertutup kembali.
4. Temukan semua 8 pasangan dengan langkah sesedikit mungkin.

## 📁 Struktur Proyek

```
.
├── Flippable.java    # Interface: kontrak objek yang bisa dibalik
├── Card.java         # Abstract class: kerangka umum kartu
├── LetterCard.java   # Kartu huruf
├── NumberCard.java   # Kartu angka
├── SymbolCard.java   # Kartu simbol
├── Deck.java         # ADT kumpulan kartu
└── MemoryCard.java   # GUI, logika permainan, dan method main
```

## 🧩 Diagram Class

```mermaid
classDiagram
    class Flippable {
        <<interface>>
        +flipUp()
        +flipDown()
        +isFaceUp() boolean
    }
    class Card {
        <<abstract>>
        #String value
        -boolean faceUp
        -boolean matched
        +getFace()* String
        +getColor()* Color
        +getTypeName()* String
        +isMatched() boolean
        +setMatched(boolean)
        +matches(Card) boolean
    }
    class Deck {
        -List~Card~ cards
        +add(Card)
        +get(int) Card
        +size() int
        +shuffle()
        +createDefault()$ Deck
    }

    Flippable <|.. Card
    Card <|-- LetterCard
    Card <|-- NumberCard
    Card <|-- SymbolCard
    Deck o-- Card
    MemoryCard --> Deck
```

## 📚 Konsep OOP yang Diterapkan

| Konsep              | Penerapan |
|---------------------|-----------|
| **Interface**       | `Flippable` menentukan operasi `flipUp()`, `flipDown()`, dan `isFaceUp()`. |
| **Abstraction**     | `Card` adalah abstract class yang tidak bisa diinstansiasi langsung. |
| **Inheritance**     | `LetterCard`, `NumberCard`, dan `SymbolCard` mewarisi `Card`. |
| **Polymorphism**    | GUI memanggil `getFace()`, `getColor()`, dan `getTypeName()` lewat tipe `Card`, hasilnya mengikuti objek aslinya. |
| **Encapsulation**   | Status kartu dan daftar kartu bersifat `private`, diakses lewat method. |
| **ADT**             | `Deck` menyediakan operasi `add`, `get`, `size`, dan `shuffle` tanpa membuka cara penyimpanannya. |
