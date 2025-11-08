package Latihan.Oktober21_2025;
import java.util.Scanner;
public class PenilaianLulusGagal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input nilai anda: ");
        int nilai = sc.nextInt();

        if (nilai >= 75) {
            System.out.println("Anda lulus");
        } else {
            System.out.println("Anda tidak lulus");
        }
    sc.close();
    }
}
