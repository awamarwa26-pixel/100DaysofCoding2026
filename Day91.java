
import java.util.Scanner;

public class Day91 {

    // Method menggunakan keyword return
    static int penjumlahan(int angka1, int angka2) {
        int hasil = angka1 + angka2;
        return hasil;
    }

    public static void main(String[] args) {

        Scanner awa = new Scanner(System.in);

        System.out.println("=== DAY 91 - KEYWORD RETURN ===");

        System.out.print("Masukkan angka pertama: ");
        int angka1 = awa.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = awa.nextInt();

        int hasil = penjumlahan(angka1, angka2);

        System.out.println("----------------------------");
        System.out.println("Hasil penjumlahan: " + hasil);

        awa.close();
    }
}
