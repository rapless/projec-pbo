package kasir;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainKasir extends JFrame {

    private JTextField tfNama, tfJumlah, tfBayar;
    private JComboBox<Product> cbProduk;
    private JTextArea taStruk;

    private static ArrayList<Product> daftarProduk = new ArrayList<>();
    private static Set<String> daftarPembeli = new HashSet<>();

    public MainKasir() {
        setTitle("TOKO VAPE - KASIR");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initProduk();
        initUI();
    }

    private void initProduk() {
        daftarProduk.add(new VapeProduct("Liquid Strawberry", 50000));
        daftarProduk.add(new VapeProduct("Liquid Mango", 60000));
        daftarProduk.add(new VapeProduct("Liquid Mint", 55000));
        daftarProduk.add(new VapeProduct("Liquid Apel", 70000));
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("TOKO VAPE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(lblTitle, BorderLayout.NORTH);

        /* ================= INPUT ================= */
        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(new EmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        tfNama = new JTextField();
        tfJumlah = new JTextField();
        tfBayar = new JTextField();

        cbProduk = new JComboBox<>(daftarProduk.toArray(new Product[0]));
        cbProduk.setRenderer((list, v, i, s, f) ->
                new JLabel(v.getNama() + " - Rp " + v.getHarga())
        );

        JButton btnProses = new JButton("Proses");
        JButton btnUpdate = new JButton("Update Nama");
        JButton btnView = new JButton("Lihat Data");

        int y = 0;
        gbc.gridx = 0; gbc.gridy = y;
        panelInput.add(new JLabel("Nama Pembeli"), gbc);
        gbc.gridx = 1;
        panelInput.add(tfNama, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        panelInput.add(new JLabel("Produk"), gbc);
        gbc.gridx = 1;
        panelInput.add(cbProduk, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        panelInput.add(new JLabel("Jumlah"), gbc);
        gbc.gridx = 1;
        panelInput.add(tfJumlah, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        panelInput.add(new JLabel("Uang Bayar"), gbc);
        gbc.gridx = 1;
        panelInput.add(tfBayar, gbc);

        gbc.gridx = 0; gbc.gridy = ++y;
        panelInput.add(btnProses, gbc);
        gbc.gridx = 1;
        panelInput.add(btnUpdate, gbc);

        gbc.gridx = 0; gbc.gridy = ++y; gbc.gridwidth = 2;
        panelInput.add(btnView, gbc);

        /* ================= STRUK ================= */
        taStruk = new JTextArea(10, 40);
        taStruk.setFont(new Font("Consolas", Font.PLAIN, 14));
        taStruk.setEditable(false);

        JScrollPane scrollStruk = new JScrollPane(taStruk);
        scrollStruk.setBorder(BorderFactory.createTitledBorder("Struk"));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(panelInput, BorderLayout.NORTH);
        center.add(scrollStruk, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        btnProses.addActionListener(e -> prosesTransaksi());
        btnUpdate.addActionListener(e -> updateNamaPembeli());
        btnView.addActionListener(e -> tampilkanSemuaData());
    }

    /* ================= CREATE ================= */
    private void prosesTransaksi() {
        try {
            String nama = tfNama.getText();
            daftarPembeli.add(nama);

            int jumlah = Integer.parseInt(tfJumlah.getText());
            int bayar = Integer.parseInt(tfBayar.getText());

            Product p = (Product) cbProduk.getSelectedItem();
            Transaction t = new Transaction(nama, p, jumlah);

            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO transaksi (nama_pembeli, nama_produk, harga, jumlah, total) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, nama);
            ps.setString(2, p.getNama());
            ps.setInt(3, p.getHarga());
            ps.setInt(4, jumlah);
            ps.setDouble(5, t.getTotalBayar());

            ps.executeUpdate();
            ps.close();
            c.close();

            taStruk.setText(new Struk().generate(t, bayar));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /* ================= UPDATE ================= */
    private void updateNamaPembeli() {
        String namaLama = JOptionPane.showInputDialog(this, "Nama lama:");
        String namaBaru = JOptionPane.showInputDialog(this, "Nama baru:");

        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                "UPDATE transaksi SET nama_pembeli=? WHERE nama_pembeli=?"
            );
            ps.setString(1, namaBaru);
            ps.setString(2, namaLama);

            int hasil = ps.executeUpdate();
            ps.close();
            c.close();

            JOptionPane.showMessageDialog(this,
                    hasil + " data berhasil diupdate");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /* ================= READ ================= */
    private void tampilkanSemuaData() {
        JFrame frame = new JFrame("Data Transaksi");
        frame.setSize(700, 400);

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Nama", "Produk", "Jumlah", "Total"}, 0
        );

        try {
            Connection c = DBConnection.getConnection();
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery("SELECT * FROM transaksi");

            while (r.next()) {
                model.addRow(new Object[]{
                        r.getInt("id_transaksi"),
                        r.getString("nama_pembeli"),
                        r.getString("nama_produk"),
                        r.getInt("jumlah"),
                        r.getDouble("total")
                });
            }

            r.close();
            s.close();
            c.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainKasir().setVisible(true));
    }
}
