import java.util.Scanner;

public class Day99_ParameterScanner {

    // 1 Parameter
    static void sapa(String nama) {
        System.out.println("Halo, " + nama + "!");
    }

    // 2 Parameter
    static void kenalan(String nama, int umur) {
        System.out.println("Nama saya " + nama + ", umur " + umur + " tahun");
    }

    // 3 Parameter + Return
    static double gajiBersih(double pokok, double tunjangan, double potongan) {
        return pokok + tunjangan - potongan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input untuk sapa
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();
        sapa(nama); // nama dikirim jadi argumen

        // Input untuk kenalan
        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();
        input.nextLine(); // buang enter
        kenalan(nama, umur);

        // Input untuk gaji
        System.out.print("Masukkan gaji pokok: ");
        double pokok = input.nextDouble();
        System.out.print("Masukkan tunjangan: ");
        double tunjangan = input.nextDouble();
        System.out.print("Masukkan potongan: ");
        double potongan = input.nextDouble();

        double gaji = gajiBersih(pokok, tunjangan, potongan);
        System.out.println("Gaji Bersih: Rp " + gaji);

        input.close();
    }
  }
