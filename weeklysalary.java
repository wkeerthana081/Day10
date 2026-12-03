import java.util.Scanner;

public class weeklysalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter working hours: ");
        int hours = sc.nextInt();

        double salary;

        if (hours <= 40) {
            salary = hours * 200;
        }
        else {
            salary = (40 * 200) + ((hours - 40) * 300);
        }

        System.out.println("Weekly Salary: ₹" + salary);

        sc.close();
    }
}
