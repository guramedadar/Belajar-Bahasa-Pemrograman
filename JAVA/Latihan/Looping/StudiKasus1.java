/*
Buatlah program yang menampilkan angka 1-100, 
tetapi hanya menampilkan angka yang habis dibagi 3.
*/

package Latihan.Looping;

public class StudiKasus1{
    public static void main (String[] args){

        System.out.println("===== MENAMPILKAN ANGKA 1-100 =====");

        System.out.print("Angka yang habis dibagi 3 dari 1 sampai 100 adalah: ");

        for (int i = 1; i < 100; i++) {
            if (i % 3 == 0) {
                System.out.printf("%d ", i);
            }
        }
    }
}