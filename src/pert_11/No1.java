package pert_11;


import java.util.Scanner;
import java.util.*;

public class No1 {
    public static void main (String[] arg){
        Scanner sc = new Scanner(System.in);

        try{
        System.out.print("masukan no pertama : ");
        int a = sc.nextInt();

        System.out.print("masukan no ke dua : ");
        int b = sc.nextInt();
        
        int hasil = a / b;
        System.out.print("hasil = " + hasil);
        }
        catch(ArithmeticException e){
            System.out.println(" EROR : PEMBAGIAN DENGAN NULL");
        }
        catch(InputMismatchException e){
            System.out.println("EROR : INPUT BUKAN ANGKA");
        }
        finally{
            System.out.println("BERHASIL");
        }
        sc.close();
    }
    
}
