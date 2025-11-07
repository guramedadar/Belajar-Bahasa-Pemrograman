/*
Buatlah program yang meminta pengguna memasukkan nilai-nilai ujian & menghitung rata-rata
nilai tersebut. Program berhenti ketika pengguna memasukkan nilai -1.
*/

package Latihan.Looping;

import java.util.*;

public class StudiKasus2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlah = 0;
        int nilai;
        int total = 0;
 
        while (true) {
            System.out.print("Masukkan nilai raport (ketik selesai untuk berhenti): ");
            nilai = sc.nextInt();

            if (nilai < 0) {
                break;
            }

            total += nilai;
            jumlah++;
        }

        if (jumlah == 0) {
            System.out.println("Tidak ada nilai yang diimput");
        } else {
            float rata2 = (float) total / jumlah;
            System.out.println("Rata-rata nilai adalah: " + rata2);
        }

        sc.close();
    }
}
