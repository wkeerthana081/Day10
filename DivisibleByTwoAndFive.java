
import java.util.Scanner;

public class DivisibleByTwoAndFive {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println("Numbers divisible by both 2 and 5:");

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
