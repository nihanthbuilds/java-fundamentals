import java.util.*;
public class AttendanceManagmentSystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of students:");
        int n = sc.nextInt();
        String students[] = new String[n];
        String status[] = new String[n];
        int present = 0;
        int absent = 0;
        for(int i = 0; i < n; i++){
            System.out.println("student "+(i + 1));
            sc.nextLine();
            System.out.println("enter the name: ");
            students[i] = sc.next();
            System.out.println("(P) present or (A) absent: ");
            status[i] = sc.next();
            if(status[i].equals("P") || status[i].equals("A")){
                if(status[i].equals("P")){
                    present++;
                }
                else{
                    absent++;
                }
            }
            else{
                System.out.println("invalid answer");;
            }
        }
        double percentage = (present*100)/n;
        System.out.println("----------------------");
        System.out.println("total number of students: "+n);
        System.out.println("attendence percentage: "+percentage);
        System.out.println("Present: "+present);
        System.out.println("Absent: "+absent);
        for (int i = 0; i < n; i++){
            if(status[i].equals("A")){
                System.out.println(students[i]);
            }
        }
        sc.close();
    }
}