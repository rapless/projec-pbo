package kasir;

class Product {
    private final String nama;
    private final int harga;

    public Product(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    // Polymorphism
    public double getDiskon(int jumlah) {
        return 0;
    }
}

