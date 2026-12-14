import java.util.*;
public class BankManagmentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter how many customers: ");
        int n = sc.nextInt();
        int accountNumbers[] = new int[n];
        String customerName[] = new String[n];
        double accountBalance[] = new double[n];
        for(int i = 0; i < n; i++){
            System.out.println("Customer "+(i+1));
            sc.nextLine();
            System.out.println("enter Customer Name:");
            customerName[i] = sc.nextLine();
            System.out.println("enter Account Number: ");
            accountNumbers[i] = sc.nextInt();
            System.out.println("initial balance:");
            accountBalance[i] = sc.nextDouble();
        }
        System.out.println("--------------------------------");
        for(int i = 0; i < n; i++){
            System.out.println((i+1)+customerName[i]);
        }
        System.out.println("remember your customer number");
        int choice;
        do {
            System.out.println("enter the customer number:");
            int num = sc.nextInt();
            if(num > n || num <= 0){
                System.out.println("invalid number");
            }
            System.out.println("1.deposit");
            System.out.println("2.withdraw");
            System.out.println("3.exit");
            System.out.println("enter the choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("balance ="+accountBalance[num-1]);
                    System.out.println("enter the amount to deposit: ");
                    double deposit = sc.nextDouble();
                    accountBalance[num - 1] = accountBalance[num - 1] + deposit;
                    System.out.println("updated balance is: "+(accountBalance[num-1]));
                    break;
                case 2:
                    System.out.println("balance ="+accountBalance[num-1]);
                    System.out.println("enter the amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if(withdraw >= accountBalance[num - 1]){
                        System.out.println("insufficient balance");
                    }
                    else{
                        accountBalance[num - 1] = accountBalance[num - 1] - withdraw;
                    }
                    System.out.println("updated balance is: "+(accountBalance[num-1]));
                    break;
                case 3:
                    System.out.println("thank you!");
                    break;
                default:
                    System.out.println("invalid choice");
            }
        } while (choice != 3);
        sc.close();
    }
}
