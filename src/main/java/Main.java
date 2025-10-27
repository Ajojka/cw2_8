import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Program obliczajacy silnie dla liczby calkowitej");
        System.out.print("Podaj liczbe n w zakresie od 0 do 20: ");
        int n = scanner.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Blad wprowadzenia liczby");
            scanner.close();
            return;
        }

        long silnia = 1;

        for (int i = 1; i <= n; i++) {
            silnia *= i;
        }

        System.out.println(n + "! = " + silnia);

        scanner.close();
    }
}
