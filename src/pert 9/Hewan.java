public class Hewan {
    String nama;
    int usia;

    Hewan(String nama, int usia) {
        this.nama = nama;
        this.usia = usia;
    }

    public static void main(String[] args) {

        Kucing k1 = new Kucing("Oyen", 2);

        System.out.println("Nama Kucing : " + k1.nama);
        System.out.println("Usia Kucing : " + k1.usia + " tahun");

        k1.bersuara();
    }
}

class Kucing extends Hewan {

    Kucing(String nama, int usia) {
        super(nama, usia);
    }

    void bersuara() {
        System.out.println("Meong!");
    }
}