import java.util.*;
class BankAccount{
        private String name;
        private double balance;

        public BankAccount(String name, double balance) {
            this.name = name;
            this.balance = balance;
        }
        public void deposit(double amount){
            if(amount > 0){
                balance += amount;
                System.out.println("Deposit Successful");
            }
            else{
                System.out.println("Invalid amount");
            }
        }
        public void withdraw(double amount){
            if(amount <= 0){
                System.out.println("Invalid amount");
            }
            else if(amount <= balance){
                balance =- amount;
                System.out.println("withdrawal succesful");
            }
            else{
                System.out.println("Insufficient balance");
            }
        }
        public void displayBalance(){
            System.out.println("account holder"+name);
            System.out.println("balance:"+balance);
        }
    }
public class MiniBankingApplications {
    public static void main(String[] args) {
        System.out.println("----------------------");
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("Nihanth",1000);
        int choice;
        do{
            System.out.println("1.check balance");
            System.out.println("2.deposit");
            System.out.println("3.withdraw");
            System.out.println("4.exit");
            
            System.out.println("enter choice:");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    account.displayBalance();
                    break;
                case 2:
                    System.out.println("enter amount:");
                    account.deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.println("enter amount:");
                    account.withdraw(sc.nextDouble());
                    break;
                case 4:
                    System.out.println("thank you");
                    break;
                default:
                    System.out.println("invalid choice");
            }
        }while(choice != 4);
        sc.close();
    }
}
