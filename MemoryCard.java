import javax.swing.*;
import java.awt.*;

/**
 * Class GUI utama. Class ini tidak tahu jenis kartu apa yang ada di deck:
 * ia hanya memanggil getFace(), getColor(), matches() pada tipe Card.
 * Itulah POLYMORPHISM: method yang sama, hasil berbeda tergantung objeknya.
 */
public class MemoryCard extends JFrame {

    private static final int PAIRS = 8;
    private static final int PREVIEW_MS = 3000; // lama pratinjau kartu (milidetik)

    private final JButton[] buttons = new JButton[PAIRS * 2];
    private Deck deck; // ADT Deck

    private final JLabel lblMoves = new JLabel("Langkah: 0");
    private final JLabel lblPairs = new JLabel("Pasangan: 0/" + PAIRS);
    private final JLabel lblInfo = new JLabel(" ");

    private Timer previewTimer;
    private int firstIndex = -1;
    private int moves = 0;
    private int matched = 0;
    private boolean busy = false;

    public MemoryCard() {
        setTitle("Memory Card (OOP)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel atas: info langkah dan pasangan
        JPanel top = new JPanel(new GridLayout(1, 2));
        lblMoves.setHorizontalAlignment(SwingConstants.CENTER);
        lblPairs.setHorizontalAlignment(SwingConstants.CENTER);
        lblMoves.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblPairs.setFont(new Font("SansSerif", Font.BOLD, 16));
        top.add(lblMoves);
        top.add(lblPairs);
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(top, BorderLayout.NORTH);

        // Panel tengah: papan kartu 4x4
        JPanel board = new JPanel(new GridLayout(4, 4, 8, 8));
        board.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        for (int i = 0; i < buttons.length; i++) {
            final int index = i;
            JButton btn = new JButton("?");
            btn.setFont(new Font("SansSerif", Font.BOLD, 32));
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(90, 90));
            btn.addActionListener(e -> onCardClick(index));
            buttons[i] = btn;
            board.add(btn);
        }
        add(board, BorderLayout.CENTER);

        // Panel bawah: info status dan tombol main ulang
        JButton btnRestart = new JButton("Main Ulang");
        btnRestart.addActionListener(e -> newGame());
        lblInfo.setFont(new Font("SansSerif", Font.ITALIC, 14));
        JPanel bottom = new JPanel();
        bottom.add(lblInfo);
        bottom.add(btnRestart);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(bottom, BorderLayout.SOUTH);

        newGame();

        pack();
        setLocationRelativeTo(null);
    }

    private void newGame() {
        if (previewTimer != null) previewTimer.stop();

        deck = Deck.createDefault(); // buat deck baru
        deck.shuffle();              // acak urutan

        // Perlihatkan semua kartu dulu
        for (int i = 0; i < deck.size(); i++) {
            showCard(i);
        }

        firstIndex = -1;
        moves = 0;
        matched = 0;
        busy = true; // klik dikunci selama pratinjau
        updateLabels();
        lblInfo.setText("Hafalkan posisi kartu...");

        previewTimer = new Timer(PREVIEW_MS, e -> {
            for (int i = 0; i < deck.size(); i++) {
                hideCard(i);
            }
            busy = false;
            lblInfo.setText("Cocokkan semua pasangan!");
        });
        previewTimer.setRepeats(false);
        previewTimer.start();
    }

    private void onCardClick(int index) {
        Card card = deck.get(index);

        // Abaikan klik jika sedang menunggu, kartu sudah cocok, atau sudah terbuka
        if (busy || card.isMatched() || card.isFaceUp()) return;

        showCard(index);

        if (firstIndex == -1) {
            firstIndex = index; // kartu pertama
            return;
        }

        // Kartu kedua
        moves++;
        updateLabels();
        final int a = firstIndex;
        final int b = index;
        firstIndex = -1;

        if (deck.get(a).matches(deck.get(b))) {
            deck.get(a).setMatched(true);
            deck.get(b).setMatched(true);
            markMatched(a);
            markMatched(b);
            matched++;
            updateLabels();
            if (matched == PAIRS) {
                JOptionPane.showMessageDialog(this,
                        "Selamat! Kamu menyelesaikan game dalam " + moves + " langkah.",
                        "Menang", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            busy = true;
            Timer timer = new Timer(800, e -> {
                hideCard(a);
                hideCard(b);
                busy = false;
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    // Polymorphism: getFace(), getColor(), getTypeName() berbeda tiap jenis kartu
    private void showCard(int i) {
        Card c = deck.get(i);
        c.flipUp();
        buttons[i].setText(c.getFace());
        buttons[i].setBackground(c.getColor());
        buttons[i].setToolTipText("Jenis kartu: " + c.getTypeName());
    }

    private void hideCard(int i) {
        deck.get(i).flipDown();
        buttons[i].setText("?");
        buttons[i].setBackground(new Color(120, 160, 220));
        buttons[i].setToolTipText(null);
    }

    private void markMatched(int i) {
        buttons[i].setBackground(new Color(150, 220, 150));
    }

    private void updateLabels() {
        lblMoves.setText("Langkah: " + moves);
        lblPairs.setText("Pasangan: " + matched + "/" + PAIRS);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemoryCard().setVisible(true));
    }
}
