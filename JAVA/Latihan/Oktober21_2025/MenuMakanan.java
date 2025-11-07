package Latihan.Oktober21_2025;
import java.util.Scanner;

public class MenuMakanan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Daftar Menu Hari Ini ===");
        System.out.println("1. Nasi Goreng \n2. Mie Goreng \n3. Sate");
        System.out.println("Pilih menu makanan anda (dalam angka): ");
        int menu = sc.nextInt();

        switch (menu) {
            case 1:
                System.out.println("Anda memilih Nasi Goreng");
                break;
            case 2:
                System.out.println("Anfa memilih Mie Goreng");
                break;
            case 3:
                System.out.println("Anda memilih Sate");
            default:
                System.out.println("Angka yang anda masukkan tidak ada di menu");
                break;
        }

        sc.close();
    }
}
