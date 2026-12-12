import java.util.*;
public class BillCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of products purchased:");
        int n = sc.nextInt();
        String products[] = new String[n];
        double price[] = new double[n];
        int quantity[] = new int[n];
        double totalPrice = 0;
        double discount = 0;
        for(int i = 0; i < n; i++){
            System.out.println("Product "+(i+1));
            sc.nextLine();
            System.out.println("enter the product:");
            products[i] = sc.nextLine();
            System.out.println("enter the price:");
            price[i] = sc.nextDouble();
            System.out.println("enter the quantity:");
            quantity[i] = sc.nextInt();
            double amount = price[i]*quantity[i];
            totalPrice = totalPrice + amount;
        }
        if(totalPrice > 10000){
            discount = totalPrice*0.20;
        }
        double finalAmount = totalPrice-discount;
        for(int i = 0;i < n; i++){
            System.out.println("Product"+products[i]+"- Quantity"+quantity[i]+"- Price"+price[i]+"="+price[i]*quantity[i]);
            System.out.println("------------");
        }
        System.out.println("Final Amount:"+finalAmount);
        System.out.println("discount given:"+discount);
        sc.close();
    }
}