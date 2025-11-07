package Latihan.Oktober21_2025;
import java.util.Scanner;
public class InputPasswordPlus {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String pass;

        System.out.print("Masukkan Password anda: ");
        pass = sc.nextLine();

        while (!pass.equalsIgnoreCase("admin123")) {
            System.out.println("Password anda salah, silahkan masukkan lagi!");
            System.out.print("Masukkan Password anda: ");
            pass = sc.nextLine();

            if (pass.equalsIgnoreCase("admin123")) {
                System.out.println("Password anda benar!");
                break;
            }
        }

    sc.close();
    }
}
