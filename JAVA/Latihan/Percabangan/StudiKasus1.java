package Latihan.Percabangan;
import java.util.Scanner;
public class StudiKasus1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== MENENTUKAN GRADE NILAI =====");
        
        while (true) {
            System.out.print("Masukkan nilai anda (masukkan nilai -1 untuk berhenti): ");
            float nilai = sc.nextFloat();

            if (nilai >= 90 && nilai <= 100) {
                System.out.println("Grade nilai anda adalah A");
            } else if (nilai >= 80 && nilai < 90) {
                System.out.println("Grade nilai anda adalah B");
            } else if (nilai >= 70 && nilai < 80) {
                System.out.println("Grade nilai anda adalah C");
            } else if (nilai >= 60 && nilai < 70) {
                System.out.println("Grade nilai anda adalah D");
            } else if (nilai >= 0 && nilai < 60) {
                System.out.println("Grade nilai anda adalah E");
            } else {
                break;
            }
        }
    }    
}