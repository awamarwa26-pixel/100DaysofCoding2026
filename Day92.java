
import java.util.Scanner;

public class Day92 {

     // Method pakai return untuk ceil
        static double cekCeil(double angka) {
            return Math.ceil(angka);
        }

     // Method pakai return untuk floor
        static double cekFloor(double angka) {
            return Math.floor(angka);
        }
    
     // Method pakai return untuk round
        static long cekRound(double angka) {
            return Math.round(angka);
        }
    public static void main(String[] args) {
        Scanner awa = new Scanner(System.in);

        System.out.println("=== DAY 92 - CEIL, FLOOR, ROUND ===");

        System.out.print("Masukkan angka desimal :");
        double angka = awa.nextDouble();

        double hasilceil = cekCeil(angka);
        double hasilFloor = cekFloor(angka);
        double hasilRound = cekRound(angka);


        System.out.println("----------------------------------");
        System.out.println("Angka asli : " + angka);
        System.out.println("Ceil : " + hasilceil);
        System.out.println("Floor : " + hasilFloor);
        System.out.println("Round : " + hasilRound);
    
    }
}
