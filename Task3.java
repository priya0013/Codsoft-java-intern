import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usdToInr = 83.5;
        double eurToInr = 90.2;
        double usdToEur = 0.92;

        System.out.println("Simple Currency Converter");
        System.out.println("Available Currencies: USD, INR, EUR");

        System.out.print("Enter Base Currency: ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter Target Currency: ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double converted = 0;
        if(base.equals("USD") && target.equals("INR")) {
            converted = amount * usdToInr;
        } else if (base.equals("INR") && target.equals("USD")) {
            converted = amount / usdToInr;
        } else if (base.equals("EUR") && target.equals("INR")) {
            converted = amount * eurToInr;
        } else if (base.equals("INR") && target.equals("EUR")) {
            converted = amount / eurToInr;
        } else if (base.equals("USD") && target.equals("EUR")) {
            converted = amount * usdToEur;
        } else if (base.equals("EUR") && target.equals("USD")) {
            converted = amount / usdToEur;
        } else {
            System.out.println("Conversion not available for this.");
            sc.close();
            return;
        }

        System.out.printf("\n%.2f %s = %.2f %s\n", amount, base, converted, target);

        sc.close();
    }
}
