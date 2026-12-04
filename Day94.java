import java.util.Scanner;

public class LatihanSederhana {
    // Method void dengan parameter
    static void cetakNama(String nama) {
        System.out.println("Halo, " + nama + "!");
        System.out.println("Selamat belajar Java!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Kamu: ");
        String nama = input.nextLine();

        // Panggil method void
        cetakNama(nama);
        
    }
}
