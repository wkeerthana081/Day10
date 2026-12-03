
import java.util.Scanner;

public class FirstLastDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int last = num % 10;
        int first = num;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First digit: " + first);
        System.out.println("Last digit: " + last);

        sc.close();
    }
}
