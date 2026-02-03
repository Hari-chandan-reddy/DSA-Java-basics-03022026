
import java.util.Scanner;


public class FindANumber {
    public boolean findANumber(int num, int num1) {
        int original = num;
        int digit = 0;
        boolean found = false;

        while (num != 0) {
            digit = num % 10;

            if(digit == num1) {
                found = true;
                break;
            }

            num /= 10;
        }

        return found;
    }

    public static void main(String[] args) {
        int num;
        int num1;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        num = scanner.nextInt();

        System.out.print("Enter a number to search: ");
        num1 = scanner.nextInt();

        FindANumber fn = new FindANumber();
        if(fn.findANumber(num, num1) == true) {
            System.out.println(num1 + " found in " + num);
        } else {
            System.out.println(num1 + " not found in " + num);
        }
    }
}