package pert5;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Set;
import java.util.HashSet;

class Product {
    private final String nama;
    private final int harga;

    public Product(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }

    // polymorphism
    public double getDiskon(int jumlah) {
        return 0;
    }
}

class VapeProduct extends Product {
    public VapeProduct(String nama, int harga) {
        super(nama, harga);
    }

    // override
    @Override
    public double getDiskon(int jumlah) {
        int total = getHarga() * jumlah;
        return jumlah > 3 ? total * 0.10 : 0;
    }
}

class Transaction {
    private final String pembeli;
    private final Product produk;
    private final int jumlah;

    public Transaction(String pembeli, Product produk, int jumlah) {
        this.pembeli = pembeli;
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public double getDiskon() {
        return produk.getDiskon(jumlah); // polymorphism
    }

    public double getTotalBayar() {
        int total = produk.getHarga() * jumlah;
        return total - getDiskon();
    }

    public String getPembeli() { return pembeli; }
    public Product getProduk() { return produk; }
    public int getJumlah() { return jumlah; }
}

class Struk {
    public void print(Transaction t, double bayar) {
        double kembalian = bayar - t.getTotalBayar();

        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama pembeli : " + t.getPembeli());
        System.out.println("Nama produk  : " + t.getProduk().getNama());
        System.out.println("Harga satuan : Rp" + t.getProduk().getHarga());
        System.out.println("Jumlah beli  : " + t.getJumlah());
        System.out.println("Diskon       : Rp" + t.getDiskon());
        System.out.println("Total bayar  : Rp" + t.getTotalBayar());
        System.out.println("Uang bayar   : Rp" + bayar);
        System.out.println("Kembalian    : Rp" + kembalian);
    }
}

public class MainKasir {

    // ARRAYLIST
    static ArrayList<Product> daftarProduk = new ArrayList<>();

    // HASHSET
    static Set<String> daftarPembeli = new HashSet<>();

    public static void menu() {
        System.out.println("=== TOKO VAPE ===");
        for (int i = 0; i < daftarProduk.size(); i++) {
            Product p = daftarProduk.get(i);
            System.out.println((i + 1) + ". " + p.getNama() + " - Rp" + p.getHarga());
        }
        System.out.print("Pilih produk: ");
    }

    public static void main(String[] args) {

        // add() ArrayList
        daftarProduk.add(new VapeProduct("Liquid Strawberry", 50000));
        daftarProduk.add(new VapeProduct("Liquid Mango", 60000));
        daftarProduk.add(new VapeProduct("Liquid Mint", 55000));
        daftarProduk.add(new VapeProduct("Liquid Apel", 70000));

        try (Scanner input = new Scanner(System.in)) {

            System.out.print("Nama pembeli: ");
            String nama = input.nextLine();

            // add() HashSet
            if (!daftarPembeli.add(nama)) {
                System.out.println("Pembeli sudah pernah transaksi!");
            }

            menu();
            int pilih = input.nextInt();

            if (pilih < 1 || pilih > daftarProduk.size()) {
                throw new IllegalArgumentException("Pilihan tidak valid!");
            }

            // get()
            Product produk = daftarProduk.get(pilih - 1);

            System.out.print("Jumlah beli: ");
            int jumlah = input.nextInt();

            Transaction t = new Transaction(nama, produk, jumlah);

            // contains()
            if (!daftarProduk.contains(produk)) {
                throw new IllegalArgumentException("Produk tidak tersedia!");
            }

            System.out.print("Uang dibayarkan: Rp");
            double bayar = input.nextDouble();

            if (bayar < t.getTotalBayar()) {
                throw new IllegalArgumentException("Uang tidak cukup!");
            }

            // size()
            System.out.println("Jumlah produk tersedia: " + daftarProduk.size());
            System.out.println("Jumlah pembeli unik   : " + daftarPembeli.size());

            new Struk().print(t, bayar);

        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}