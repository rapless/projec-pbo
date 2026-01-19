package test;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/* ===== OOP ===== */

class Product {
    private final String nama;
    private final int harga;

    public Product(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }

    public double getDiskon(int jumlah) {
        return 0;
    }
}

class VapeProduct extends Product {
    public VapeProduct(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double getDiskon(int jumlah) {
        int total = getHarga() * jumlah;
        return jumlah > 3 ? total * 0.10 : 0;
    }
}

class Transaction {
    private final Product produk;
    private final int jumlah;

    public Transaction(Product produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public double getDiskon() {
        return produk.getDiskon(jumlah);
    }

    public double getTotal() {
        return (produk.getHarga() * jumlah) - getDiskon();
    }
}

/* ===== GUI ===== */

public class KasirGUI extends JFrame {

    ArrayList<Product> daftarProduk = new ArrayList<>();

    JTextField tfNama = new JTextField();
    JTextField tfJumlah = new JTextField();
    JTextField tfBayar = new JTextField();
    JTextField tfHarga = new JTextField();

    JTextField tfDiskon = new JTextField();
    JTextField tfTotal = new JTextField();
    JTextField tfKembali = new JTextField();

    JComboBox<String> cbProduk;

    public KasirGUI() {
        setTitle("Kasir Toko Vape");
        setSize(450, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        /* DATA PRODUK */
        daftarProduk.add(new VapeProduct("Liquid Strawberry", 50000));
        daftarProduk.add(new VapeProduct("Liquid Mango", 60000));
        daftarProduk.add(new VapeProduct("Liquid Mint", 55000));

        String[] namaProduk = daftarProduk.stream()
                .map(Product::getNama)
                .toArray(String[]::new);

        cbProduk = new JComboBox<>(namaProduk);

        /* === INPUT === */
        JPanel input = new JPanel(new GridLayout(10,1,5,5));
        input.setBorder(BorderFactory.createTitledBorder("Input"));

        tfHarga.setEditable(false);

        input.add(new JLabel("Nama Pembeli"));
        input.add(tfNama);

        input.add(new JLabel("Produk"));
        input.add(cbProduk);

        input.add(new JLabel("Harga"));
        input.add(tfHarga);

        input.add(new JLabel("Jumlah"));
        input.add(tfJumlah);

        input.add(new JLabel("Uang Bayar"));
        input.add(tfBayar);

        /* === OUTPUT === */
        JPanel output = new JPanel(new GridLayout(6,1,5,5));
        output.setBorder(BorderFactory.createTitledBorder("Output"));

        tfDiskon.setEditable(false);
        tfTotal.setEditable(false);
        tfKembali.setEditable(false);

        output.add(new JLabel("Diskon"));
        output.add(tfDiskon);
        output.add(new JLabel("Total Bayar"));
        output.add(tfTotal);
        output.add(new JLabel("Kembalian"));
        output.add(tfKembali);

        /* BUTTON */
        JButton btnProses = new JButton("PROSES");
        btnProses.addActionListener(e -> proses());

        JPanel panelBtn = new JPanel();
        panelBtn.add(btnProses);

        /* EVENT PILIH PRODUK → TAMPIL HARGA */
        cbProduk.addActionListener(e -> updateHarga());

        /* FRAME */
        add(input, BorderLayout.NORTH);
        add(panelBtn, BorderLayout.CENTER);
        add(output, BorderLayout.SOUTH);

        updateHarga(); // tampilkan harga awal
    }

    void updateHarga() {
        Product p = daftarProduk.get(cbProduk.getSelectedIndex());
        tfHarga.setText("Rp " + p.getHarga());
    }

    void proses() {
        try {
            int jumlah = Integer.parseInt(tfJumlah.getText());
            double bayar = Double.parseDouble(tfBayar.getText());

            Product p = daftarProduk.get(cbProduk.getSelectedIndex());
            Transaction t = new Transaction(p, jumlah);

            if (bayar < t.getTotal()) {
                JOptionPane.showMessageDialog(this, "Uang tidak cukup!");
                return;
            }

            tfDiskon.setText("Rp " + t.getDiskon());
            tfTotal.setText("Rp " + t.getTotal());
            tfKembali.setText("Rp " + (bayar - t.getTotal()));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Input angka salah!");
        }
    }

    public static void main(String[] args) {
        new KasirGUI().setVisible(true);
    }
}