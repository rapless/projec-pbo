
import java.util.Scanner;

public class sapaa {
    
    public static void sapaa(String nama) {
        
   System.out.println("helo" + nama + "selamat siang");
    }
    
public static void main(String[] args) {
 Scanner intput  = new Scanner(System.in);
 
  System.out.print("masukkan nama :");
  
  String nama = intput.nextLine();
  sapaa(nama);
  intput.close();
 }
}