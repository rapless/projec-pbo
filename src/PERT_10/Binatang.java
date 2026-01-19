package PERT_10;

class Animal {
    void suara(){
        System.out.println("suara binatang");
    }
}
class kucing extends Animal{
    @Override
    public void suara(){
        System.out.println("suara kucing meow meow");
    }
}
class Harimau extends Animal{
    @Override
    public void suara(){
        System.out.println("suara harimau row row");
    }
}

class Anjing extends Animal{
    @Override
    public void suara(){
        System.out.println("suara anjing guk guk");
    }
}

public class Binatang{
    public static void main(String[]arg){

       Binatang b1 = new Binatang(); 
        Binatang b2 = new kucing();
       Binatang b3 = new Harimau();
        Binatang b4 = new Anjing();

        b1.suara();
        b2.suara();
        b3.suara();
        b4.suara();
        
       // Animal[] hewan = new Animal[4];

       // hewan[0] = new Animal();
       // hewan[1] = new kucing();
       // hewan[2] = new Anjing();
        //hewan[3] = new Harimau();

       // for(Animal a : hewan){
       //     a.suara();
    }
  }
//}
