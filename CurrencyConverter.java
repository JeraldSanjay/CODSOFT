import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Currency Converter");
        System.out.println("1. INR to USD");
        System.out.println("2. USD to INR");

        System.out.print("Choose an option: ");
        int choice = sc.nextInt();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        double convertedAmount;

        if (choice == 1) {
            convertedAmount = amount / 86.0; // Example rate
            System.out.println("Converted Amount: $" + convertedAmount);
        } else if (choice == 2) {
            convertedAmount = amount * 86.0; // Example rate
            System.out.println("Converted Amount: ₹" + convertedAmount);
        } else {
            System.out.println("Invalid Choice");
        }

    }
}