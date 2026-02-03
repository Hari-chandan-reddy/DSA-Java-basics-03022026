import java.util.Scanner;

public class Armstrong {
    public boolean getArmstrong(int n) {
        int originalNum = n;
        int n1 = n;
        int digit = 0;
        int totalDigits = 0;
        int sum = 0;

        while (n != 0) {
            totalDigits++;
            n /= 10;
        }
        while(n1 != 0){
            digit = n1 % 10;
            sum = sum + (int)(Math.pow(digit, totalDigits));
            n1 /= 10;
        }
        
        if(originalNum == sum){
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

        Armstrong armstrong = new Armstrong();

        if(armstrong.getArmstrong(num) == true){
            System.out.print("Number is amstrong.");
        } else {
            System.out.print("Number is not amstrong.");
        }
       
    }
}