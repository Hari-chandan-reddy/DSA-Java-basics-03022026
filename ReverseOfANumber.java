import java.util.Scanner;

public class ReverseOfANumber {
    public int getReverseNumber(int n) {
        
        int digit = 0;
        int reverse = 0;

        while(n!=0){
            digit = n%10;
            reverse = (reverse * 10) + digit;
            n/=10;
        }
        
        

        /* while(n!=0){
            digit++;
            n/=10;
        } */

        return reverse;
    }

    public static void main(String[] args) {
        int num;

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        num = scanner.nextInt();

        ReverseOfANumber rn = new ReverseOfANumber();

        System.out.println("Reverse of a number is: " + rn.getReverseNumber(num));
    }
}