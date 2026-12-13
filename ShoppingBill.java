
import java.util.Scanner;

public class ShoppingBill{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid product count!");
            sc.close();
            return;
        }

        String[] name = new String[n];
        double[] price = new double[n];
        int[] quantity = new int[n];

        double total = 0;
        double discount = 0;

        int expensiveIndex = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nProduct " + (i + 1));

            sc.nextLine();

            System.out.print("Enter product name: ");
            name[i] = sc.nextLine();

            System.out.print("Enter price: ");
            price[i] = sc.nextDouble();

            System.out.print("Enter quantity: ");
            quantity[i] = sc.nextInt();

            double amount = price[i] * quantity[i];

            total = total + amount;

            if (price[i] > price[expensiveIndex]) {
                expensiveIndex = i;
            }
        }

        if (total > 5000) {
            discount = total * 0.10;
        }

        double finalBill = total - discount;

        System.out.println("\n===== SHOPPING BILL =====");

        for (int i = 0; i < n; i++) {

            System.out.println(name[i] + " - "
                    + price[i] + " x " + quantity[i]
                    + " = " + (price[i] * quantity[i]));
        }

        System.out.println("\nTotal Bill: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);

        System.out.println("Most Expensive Product: "
                + name[expensiveIndex]);

        sc.close();
    }
}
