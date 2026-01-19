package pert8;

class person {
    static class Orang {
        int umur = 25;
    }

    static class Mahasiswa extends Orang {
        String nim = "2319001";
    }

    static class Dosen extends Orang {
        String matkul = "Pemrograman Java";
    }

    static class Dokter extends Orang {
        String spesialis = "Bedah";
    }

    public static void main(String[] args) {

        Mahasiswa o1 = new Mahasiswa();
        Dosen o2 = new Dosen();
        Dokter o3 = new Dokter();

        System.out.println("=== DATA ORANG ===");
        System.out.println("Mahasiswa -> Umur: " + o1.umur + ", NIM: " + o1.nim);
        System.out.println("Dosen     -> Umur: " + o2.umur + ", Mata Kuliah: " + o2.matkul);
        System.out.println("Dokter    -> Umur: " + o3.umur + ", Spesialis: " + o3.spesialis);
    }
}