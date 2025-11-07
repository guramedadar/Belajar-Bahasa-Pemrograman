package Latihan.Oktober21_2025;

public class PencarianAngka {
    public static void main(String[] args) {
        int[] data = {3, 7, 1, 9, 5};
        int target = 9;
        boolean ditemukan = false;

        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                System.out.println("Angka ditemukan di indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Angka tidak ditemukan");
        }
    }
}
