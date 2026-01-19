package pert_11;

import java.util.Scanner;

public class No3 {
   static int bacaAngka() throws NumberFormatException{
    Scanner g = new Scanner(System.in);

    System.out.print("masukkan angka = ");
    String input = g.nextLine();

    int angka = Integer.parseInt(input);
    
    g.close();

    return angka;
   }  
    public static void main(String[] args) {
    try{
        int hasil = bacaAngka();
        System.out.println("masukan angka kamu " + hasil);
    }
    catch(NumberFormatException e){
        System.out.println("ERROR : INPUT HARUS DI UBAHHH");
        }
   }
}