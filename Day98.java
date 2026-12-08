import java.util.Scanner;

public class FibonacciRekursif {
    // Method rekursif untuk Fibonacci
    static int fibonacci(int n) {
        // Base case
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // Rekursif: panggil dirinya sendiri
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = input.nextInt();

        System.out.print("Deret Fibonacci dari 1-" + n + ": ");
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

      
    }
}
