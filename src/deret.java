import java.util.Scanner;

class deret {
    public static int deret(int n){
        if (n == 1){
            System.out.print("1");
            return 1;
        }else{
            System.out.print(n +"+");
            return n + deret( n - 1 );
    }
    }
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     
     System.out.print("Masukkan nilai N : ");
     
     int n = input.nextInt();//s
     System.out.print("Deret : ");
     int hasil = deret(n);
     System.out.print("="+ hasil);//s

    }
}