package Latihan.Oktober21_2025;
import java.util.Scanner;
public class InputPassword {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String pass;
        do {
            System.out.print("Masukkan Password Anda: ");
            pass = sc.nextLine();
        } while (!pass.equalsIgnoreCase("admin123"));

    sc.close();
    }
}
