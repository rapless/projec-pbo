package PERT_10;

import java.util.List;

public class Arraylist {
    public static void main (String[]arg){

        Animal[] hewan = new Animal[4];

        hewan[0] = new Animal();
        hewan[1] = new Cat();
        hewan[2] = new Dog();
        hewan[3] = new Tiger();

        for(Animal a : hewan){
            a.animalSound();
        }
    }
}
