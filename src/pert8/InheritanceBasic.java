package pert8;

class InheritanceBasic {
    int gaji_kipli = 1000000;
}
class  gaji extends InheritanceBasic {
    int gaji_rapli = 5000000;
}


class main {
    public static void main(String[] args) 
    {
        gaji E1 = new gaji();
     
        System.out.println("----- gaji orang ---------");
        System.out.println("gaji_kipli : " + E1.gaji_kipli + "\ngaji_rapli : "+E1.gaji_rapli);
       
    }
}

