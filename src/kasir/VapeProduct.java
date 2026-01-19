package kasir;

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
