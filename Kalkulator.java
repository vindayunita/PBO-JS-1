import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Masukkan angka pertama: ");
            double a = input.nextDouble();

            System.out.print("Masukkan operator (+, -, *, /): ");
            char op = input.next().charAt(0);

            if (op == 's' || op == 'S') {
                System.out.println("Kalkulator selesai. Terima kasih!");
                break;
            }

            System.out.print("Masukkan angka kedua: ");
            double b = input.nextDouble();

            double hasil = 0;

            switch (op) {
                case '+': hasil = tambah(a, b); break;
                case '-': hasil = kurang(a, b); break;
                case '*': hasil = kali(a, b); break;
                case '/': hasil = bagi(a, b); break;
                default:
                    System.out.println("Operator tidak valid!");
                    continue; 
            }

            System.out.printf("Hasil: %.2f\n", hasil);
            System.out.println("--------------------------");
        }
    }

    public static double tambah(double x, double y) { return x + y; }
    public static double kurang(double x, double y) { return x - y; }
    public static double kali(double x, double y) { return x * y; }
    public static double bagi(double x, double y) {
        if (y != 0) return x / y;
        System.out.println("Error: Pembagian dengan nol tidak bisa!");
        return 0;
    }
}
