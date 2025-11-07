/*
Buatlah program yang menampilkan pola segitiga angka, seperti berikut:
1
22
333
4444
55555
*/b

package Latihan.Looping;

public class StudiKasus3 {
    public static void main(String[] args) {

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}