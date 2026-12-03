
import java.util.Scanner;

public class Main {

    // Method void untuk mencetak pesan
    static void cetakPesan(String nama) {
        System.out.println("Halo, " + nama);
        System.out.println("Semoga hari mu menyenangkan!");
    }

    public static void main(String[] args) {

        Scanner awa = new Scanner(System.in);

        System.out.print("Masukkan nama Anda: ");
        String nama = awa.nextLine();

        // Memanggil method void
        cetakPesan(nama);

    
    }
}
