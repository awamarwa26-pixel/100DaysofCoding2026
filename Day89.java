import java.util.Scanner;

public class Day89 {
    // Method non-void int = mengembalikan angka
    public static int tambah(int a, int b) {
        return a + b;
    }

    // Method non-void String = mengembalikan teks
    public static String sapa(String nama) {
        return "Halo, " + nama + "! Selamat belajar Java.";
    }

    // Method non-void int = mengembalikan total array
    public static int totalArray(int[] angka) {
        int total = 0;
        for (int i = 0; i < angka.length; i++) {
            total = total + angka[i];
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner awa = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String nama = awa.nextLine();

        // Memanggil method non-void, hasilnya disimpan ke variabel
        String hasilSapa = sapa(nama);
        System.out.println(hasilSapa);

        int hasilTambah = tambah(10, 20);
        System.out.println("10 + 20 = " + hasilTambah);

        int[] angka = {10, 20, 30};
        int total = totalArray(angka);
        System.out.println("Total array = " + total);
    }
  }
