import java.util.Scanner;

class Main {
    public static int pertambahan(int a,int b){
        return a+b;
    }
    public static int kurang(int a,int b){
        return a-b;
    }
     public static int perkalian(int a,int b){
        return a*b;
    }
     public static int pembagian(int a,int b){
        return a/b;
    }
    public static int tambahan(int a,int b){
        int operator;
        int hasil = 0;

        Scanner input = new Scanner(System.in);

        System.out.println("pilih :");
        System.out.println("1. TAMBAH :"); 
        System.out.println("2. KURANG :");
        System.out.println("3. PERKALIAN :");
        System.out.println("4. PEMBAGIAN :");
        
        operator = input.nextInt();

        switch (operator) {
            case 1:
                hasil = pertambahan(a, b);
                break;
            case 2:
                hasil = kurang( a, b);
                break;
            case 3:
                hasil =perkalian(a, b);
                break;
            case 4:
                hasil = pembagian(a, b);
                break;
            default:
                break;
        }
        return hasil;
    }
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
      System.out.print("masukan no pertama : ");
      int a = input.nextInt();
      System.out.print("MASUKKAN NO KEDUA : ");
     int b = input.nextInt();
      int hasil = tambahan(a,b);
      System.out.println("="+ hasil );
    }
}