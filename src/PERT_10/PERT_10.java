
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

public class PERT_10{
    public static void main(String[]arg){

        Animal b1 = new Animal(); 
        Animal b2 = new kucing();
        Animal b3 = new Harimau();
        Animal b4 = new Anjing();

        b1.suara();
        b2.suara();
        b3.suara();
        b4.suara();
  }
}
