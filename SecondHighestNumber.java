import java.util.*;
public class SecondHighestNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[8];
        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        System.out.println("Enter the numbers:");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
            if(numbers[i] > highest) {
                second = highest;
                highest = numbers[i];
            }
            else if(numbers[i] > second &&
                    numbers[i] != highest) {
                second = numbers[i];
            }
        }
        System.out.println("Highest: " + highest);
        if(second == Integer.MIN_VALUE) {
            System.out.println("No second highest distinct number");
        }
        else {
            System.out.println("Second Highest: " + second);
        }
        sc.close();
    }
}
