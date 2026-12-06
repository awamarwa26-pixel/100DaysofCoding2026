import java.util.Scanner;

public class LuasPersegi {
    // Method non-void untuk menghitung luas persegi
    static int hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Sisi Persegi: ");
        int sisi = input.nextInt();

        int luas = hitungLuas(sisi);

        System.out.println("Luas Persegi = " + luas);

        input.close();
    }
}
