package pert_11;

import java.util.Scanner;

public class No4 {

   
    static class UserNotFoundException extends Exception {
        public UserNotFoundException(String message) {
            super(message);
        }
    }

    static class PasswordSalahException extends Exception {
        public PasswordSalahException(String message) {
            super(message);
        }
    }

   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String usernameBenar = "admin";
        String passwordBenar = "12345";

        System.out.print("Masukkan username: ");
        String user = sc.nextLine();

        System.out.print("Masukkan password: ");
        String pass = sc.nextLine();

        sc.close();
        
        try {

            // cek username
            if (!user.equals(usernameBenar)) {
                throw new UserNotFoundException("Username tidak ditemukan!");
            }

            // cek password
            if (!pass.equals(passwordBenar)) {
                throw new PasswordSalahException("Password yang kamu masukkan salah!");
            }

            System.out.println("Login berhasil! Selamat datang " + user);

        } catch (UserNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());

        } catch (PasswordSalahException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
