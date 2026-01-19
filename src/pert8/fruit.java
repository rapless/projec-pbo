package pert8;

class fruits {
   String rasa  = "manis";
}
class durian extends fruits {
    String jenis = "Durian lokal";
}
class duren_lokal extends durian {
    int harga = 100000;
}

public class fruit {
    public static void main(String[] args)
    {
        duren_lokal D = new duren_lokal();
        System.out.println("============ buah durian ============");
        System.out.println("rasa : " + D.rasa);
        System.out.println("jenis : "+ D.jenis);
        System.out.println("Harga  : " + D.harga);
    }
}