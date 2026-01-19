

public class Pegawai {
    String nama;
    double gajiPokok;

    Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    double hitungGaji() {
        return gajiPokok;
    }

    public static void main(String[] args) {

        Pegawai peg1 = new Pegawai("Budi", 3000000);
        PegawaiTetap peg2 = new PegawaiTetap("Sinta", 4000000, 1000000);
        PegawaiKontrak peg3 = new PegawaiKontrak("Rama", 2500000, 500000, 3);

        System.out.println("Gaji Pegawai Biasa   : " + peg1.hitungGaji());
        System.out.println("Gaji Pegawai Tetap   : " + peg2.hitungGaji());
        System.out.println("Gaji Pegawai Kontrak : " + peg3.hitungGaji());
    }
}

class PegawaiTetap extends Pegawai {
    double tunjangan;

    PegawaiTetap(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    @Override
    double hitungGaji() {
        return gajiPokok + tunjangan;
    }
}

class PegawaiKontrak extends Pegawai {
    double bonusPerProyek;
    int jumlahProyek;

    PegawaiKontrak(String nama, double gajiPokok, double bonusPerProyek, int jumlahProyek) {
        super(nama, gajiPokok);
        this.bonusPerProyek = bonusPerProyek;
        this.jumlahProyek = jumlahProyek;
    }

    @Override
    double hitungGaji() {
        return gajiPokok + (bonusPerProyek * jumlahProyek);
    }
}
