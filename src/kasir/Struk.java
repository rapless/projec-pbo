package kasir;


class Struk {

    public String generate(Transaction t, double bayar) {
        double kembalian = bayar - t.getTotalBayar();

        return """
        === STRUK PEMBAYARAN ===
        Nama pembeli : %s
        Nama produk  : %s
        Harga satuan : Rp%d
        Jumlah beli  : %d
        Diskon       : Rp%.0f
        Total bayar  : Rp%.0f
        Uang bayar   : Rp%.0f
        Kembalian    : Rp%.0f
        """.formatted(
                t.getPembeli(),
                t.getProduk().getNama(),
                t.getProduk().getHarga(),
                t.getJumlah(),
                t.getDiskon(),
                t.getTotalBayar(),
                bayar,
                kembalian
        );
    }
}

