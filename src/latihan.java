import java.util.Scanner;

public class latihan {
  public static int tambah(int a,int b){
   return a+b;}
   public static int kurang(int a,int b){
   return a-b;}
   public static int perkali(int a,int b){
   return a*b;}
   public static int pembagian(int a,int b){
   return a/b;}

   public static int pertambahan(int a,int b){
    int operator;
    int hasil = 0;
Scanner input=new Scanner(System.in);
    System.out.println("PILIH :");
    System.out.println("1. tambah");
     System.out.println("2. kurang");
    System.out.println("3. kali");
     System.out.println("4. bagi");

     operator = input.nextInt();

     switch (operator) {
        case 1:
            hasil = tambah(a,b);
            break;
     case 2:
     hasil = kurang( a, b);
     break;
      case 3:
     hasil =perkali( a, b);
     break;
       case 4:
     hasil =pembagian( a, b);
     break;
        default:
            break;
     }
     return hasil;
}
public static void main(String[]args){
    Scanner input=new Scanner(System.in);
System.out.println("MASUKKAN NO PERTAMA : ");
int a = input.nextInt();
System.out.println("no kedua : ");
int b = input.nextInt();
int hasil = pertambahan(a,b);
System.out.print("="+hasil);
}

}