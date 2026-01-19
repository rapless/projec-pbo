package kasir;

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

    public String getPembeli() {
        return pembeli;
    }

    public Product getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }
}
