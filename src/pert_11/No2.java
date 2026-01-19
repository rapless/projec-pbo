package pert_11;

import java.util.Scanner;

public class No2 {
    public static void main (String[] arg){
        Scanner sc = new Scanner(System.in);
    int [] angka = {1, 2, 3, 4, 5};
    int index = 0;
while (true){
    try{
        System.out.print("masukkan arry = ");
        index=sc.nextInt();

        System.out.println("data pada index " + index + " = " + angka [index]);
        break;
         }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("index" + index +"tidak valid");
            System.out.println(); }
        finally{
            System.out.println("VALIDDDD");
        }
        sc.close();
     }
    }
}