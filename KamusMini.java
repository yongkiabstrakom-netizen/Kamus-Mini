import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class KamusMini extends JFrame {
    private final HashMap<String, String> kamus = new HashMap<>();
    private JTextField inputKata;
    private JTextField outputArti;

    public KamusMini() {
        isiKamus();

        setTitle("Kamus Mini Inggris - Indonesia");
        setSize(480, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(220, 228, 240));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(9, 10, 9, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel judul = new JLabel("KAMUS MINI", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 23));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(judul, c);

        c.gridwidth = 1;
        c.gridy = 1; c.gridx = 0;
        panel.add(new JLabel("Kata (Bahasa Inggris)"), c);

        inputKata = new JTextField(20);
        c.gridx = 1;
        panel.add(inputKata, c);

        c.gridy = 2; c.gridx = 0;
        panel.add(new JLabel("Terjemahan"), c);

        outputArti = new JTextField(20);
        outputArti.setEditable(false);
        c.gridx = 1;
        panel.add(outputArti, c);

        JButton tombolTerjemahkan = new JButton("Terjemahkan");
        c.gridy = 3; c.gridx = 0; c.gridwidth = 2;
        panel.add(tombolTerjemahkan, c);

        JLabel info = new JLabel("Masukkan kata dalam Bahasa Inggris.", SwingConstants.CENTER);
        info.setFont(new Font("Arial", Font.PLAIN, 11));
        c.gridy = 4;
        panel.add(info, c);

        tombolTerjemahkan.addActionListener(e -> terjemahkan());
        inputKata.addActionListener(e -> terjemahkan());

        add(panel);
    }

    private void terjemahkan() {
        String kata = inputKata.getText().trim().toLowerCase();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            inputKata.requestFocus();
            return;
        }

        String arti = kamus.get(kata);

        if (arti == null) {
            outputArti.setText("");
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            outputArti.setText(arti);
        }
    }

    private void isiKamus() {
        kamus.put("ability", "kemampuan");
        kamus.put("about", "tentang");
        kamus.put("above", "di atas");
        kamus.put("accept", "menerima");
        kamus.put("accident", "kecelakaan");
        kamus.put("account", "akun");
        kamus.put("achieve", "mencapai");
        kamus.put("act", "bertindak");
        kamus.put("action", "tindakan");
        kamus.put("active", "aktif");
        kamus.put("address", "alamat");
        kamus.put("afraid", "takut");
        kamus.put("after", "setelah");
        kamus.put("again", "lagi");
        kamus.put("age", "usia");
        kamus.put("agree", "setuju");
        kamus.put("air", "udara");
        kamus.put("airport", "bandara");
        kamus.put("all", "semua");
        kamus.put("always", "selalu");
        kamus.put("animal", "hewan");
        kamus.put("answer", "jawaban");
        kamus.put("apple", "apel");
        kamus.put("April", "April");
        kamus.put("area", "daerah");
        kamus.put("arrive", "tiba");
        kamus.put("art", "seni");
        kamus.put("ask", "bertanya");
        kamus.put("baby", "bayi");
        kamus.put("back", "belakang");
        kamus.put("bad", "buruk");
        kamus.put("beautiful", "cantik");
        kamus.put("because", "karena");
        kamus.put("become", "menjadi");
        kamus.put("begin", "memulai");
        kamus.put("believe", "percaya");
        kamus.put("best", "terbaik");
        kamus.put("better", "lebih baik");
        kamus.put("big", "besar");
        kamus.put("bird", "burung");
        kamus.put("black", "hitam");
        kamus.put("book", "buku");
        kamus.put("both", "keduanya");
        kamus.put("boy", "anak laki-laki");
        kamus.put("bring", "membawa");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("build", "membangun");
        kamus.put("business", "bisnis");
        kamus.put("busy", "sibuk");
        kamus.put("buy", "membeli");
        kamus.put("call", "memanggil");
        kamus.put("camera", "kamera");
        kamus.put("can", "bisa");
        kamus.put("car", "mobil");
        kamus.put("care", "peduli");
        kamus.put("carry", "membawa");
        kamus.put("cat", "kucing");
        kamus.put("change", "berubah");
        kamus.put("child", "anak");
        kamus.put("city", "kota");
        kamus.put("class", "kelas");
        kamus.put("clean", "bersih");
        kamus.put("close", "menutup");
        kamus.put("cloud", "awan");
        kamus.put("coffee", "kopi");
        kamus.put("cold", "dingin");
        kamus.put("come", "datang");
        kamus.put("computer", "komputer");
        kamus.put("cook", "memasak");
        kamus.put("country", "negara");
        kamus.put("create", "membuat");
        kamus.put("day", "hari");
        kamus.put("decide", "memutuskan");
        kamus.put("different", "berbeda");
        kamus.put("difficult", "sulit");
        kamus.put("dinner", "makan malam");
        kamus.put("do", "melakukan");
        kamus.put("doctor", "dokter");
        kamus.put("dog", "anjing");
        kamus.put("door", "pintu");
        kamus.put("drink", "minum");
        kamus.put("early", "lebih awal");
        kamus.put("easy", "mudah");
        kamus.put("eat", "makan");
        kamus.put("education", "pendidikan");
        kamus.put("egg", "telur");
        kamus.put("eight", "delapan");
        kamus.put("end", "akhir");
        kamus.put("enjoy", "menikmati");
        kamus.put("enough", "cukup");
        kamus.put("example", "contoh");
        kamus.put("eye", "mata");
        kamus.put("face", "wajah");
        kamus.put("family", "keluarga");
        kamus.put("famous", "terkenal");
        kamus.put("far", "jauh");
        kamus.put("fast", "cepat");
        kamus.put("father", "ayah");
        kamus.put("feel", "merasa");
        kamus.put("find", "menemukan");
        kamus.put("finish", "menyelesaikan");
        kamus.put("food", "makanan");
        kamus.put("friend", "teman");
        kamus.put("from", "dari");
        kamus.put("future", "masa depan");
        kamus.put("game", "permainan");
        kamus.put("garden", "taman");
        kamus.put("get", "mendapatkan");
        kamus.put("girl", "anak perempuan");
        kamus.put("give", "memberi");
        kamus.put("go", "pergi");
        kamus.put("good", "baik");
        kamus.put("great", "hebat");
        kamus.put("green", "hijau");
        kamus.put("happy", "bahagia");
        kamus.put("hard", "keras");
        kamus.put("have", "memiliki");
        kamus.put("head", "kepala");
        kamus.put("health", "kesehatan");
        kamus.put("help", "membantu");
        kamus.put("home", "rumah");
        kamus.put("hope", "harapan");
        kamus.put("house", "rumah");
        kamus.put("important", "penting");
        kamus.put("learn", "belajar");
        kamus.put("life", "kehidupan");
        kamus.put("love", "cinta");
        kamus.put("make", "membuat");
        kamus.put("mother", "ibu");
        kamus.put("name", "nama");
        kamus.put("need", "membutuhkan");
        kamus.put("new", "baru");
        kamus.put("night", "malam");
        kamus.put("open", "membuka");
        kamus.put("people", "orang-orang");
        kamus.put("school", "sekolah");
        kamus.put("work", "bekerja");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
