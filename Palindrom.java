import java.util.Scanner;

public class Palindrom {
    public boolean getReverseNumber(int n) {
        int original = n;
        int digit = 0;
        int reverse = 0;

        while(n!=0){
            digit = n%10;
            reverse = (reverse * 10) + digit;
            n/=10;
        }
        
        if(original == reverse){
            return true;
        } else {
            return false;
        }

        
    }

    public static void main(String[] args) {
        int num;

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        num = scanner.nextInt();

        Palindrom pal = new Palindrom();
        if(pal.getReverseNumber(num)) {
             System.out.println("palindrom");
        } else {
             System.out.println("Not a palindrom");
        }
       
    }
}