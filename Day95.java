import java.util.Scanner;

public class Day95 {

    // Method non-void untuk penjumlahan
    static int tambah(int a, int b) {
        return a + b;
    }

    // Method non-void untuk pengurangan
    static int kurang(int a, int b) {
        return a - b;
    }

    // Method non-void untuk perkalian
    static int kali(int a, int b) {
        return a * b;
    }

    // Method non-void untuk pembagian
    static double bagi(int a, int b) {
        return (double) a / b;
    }


    public static void main(String[] args) {
        Scanner awa = new Scanner (System.in);

        System.out.print("Masukkan Angka 1: ");
        int a = awa.nextInt();

        System.out.print("Masukkan Angka 2: ");
        int b = awa.nextInt();

        System.out.println();
        System.out.println("Hasil Penjumlahan: " + tambah(a, b));
        System.out.println("Hasil Pengurangan: " + kurang(a, b));
        System.out.println("Hasil Perkalian: " + kali(a, b));
        System.out.println("Hasil Pembagian: " + bagi(a, b));

    }
}

