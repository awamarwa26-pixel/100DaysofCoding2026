import java.util.Scanner;

public class RekursifPangkat {
    static int pangkat(int a, int b) {
        if (b == 0) {
            return 1;
        }
        return a * pangkat(a, b - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Angka: ");
        int a = input.nextInt();

        System.out.print("Masukkan Pangkat: ");
        int b = input.nextInt();

        System.out.println(a + " pangkat " + b + " = " + pangkat(a, b));

       
    }
}
