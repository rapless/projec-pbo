package pert 9.bangundatar;


public class BangunDatar {

    double luas() {
        return 0;
    }

    public static void main(String[] args) {

        Persegi p = new Persegi(5);
        Lingkaran l = new Lingkaran(7);
        Segitiga s = new Segitiga(6);

        System.out.println("Luas Persegi   : " + p.luas());
        System.out.println("Luas Lingkaran : " + l.luas());
        System.out.println("Luas Segitiga  : " + s.luas());
    }
}

class Persegi extends BangunDatar {
    double sisi;

    Persegi(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return sisi * sisi;
    }
}

class Lingkaran extends BangunDatar {
    double sisi; // jari-jari

    Lingkaran(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return 3.14 * sisi * sisi;
    }
}

class Segitiga extends BangunDatar {
    double sisi;

    Segitiga(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return 0.5 * sisi * sisi; // segitiga sederhana
    }
}

