public class SumOfDigits {
    public int getSum(int n) {
        int sum = 0;
        if(n<0){
            n=-n;
        }
        while(n!=0){
            int lastDigit = n%10;
            sum += lastDigit;
            n/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        SumOfDigits sumOfDigits = new SumOfDigits();

        System.out.println("sum is: " + sumOfDigits.getSum(-123));
    }
}