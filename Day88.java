import java.util.Scanner;

public class Day88 {
    // Method void = tidak mengembalikan nilai, hanya menjalankan perintah
    public static void sapa(String nama) {
        System.out.println("Halo, " + nama + "! Selamat belajar Java.");
    }

    public static void tampilkanAngka(int[] angka) {
        System.out.print("Isi array: ");
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner awa = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String nama = awa.nextLine();

        // Memanggil method void sapa
        sapa(nama);

        int[] angka = {10, 20, 30};

        // Memanggil method void tampilkanAngka
        tampilkanAngka(angka);
    }
    }
