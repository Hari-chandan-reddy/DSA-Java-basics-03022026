public class NumOfDigits {
    public int getNumOfDigits(int n) {
        int digit = 0;
        if(n == 0){
            digit = 1;
        }
        else {
            while(n!=0){
            digit++;
            n/=10;
            }
        }
        

        while(n!=0){
            digit++;
            n/=10;
        }

        return digit;
    }

    public static void main(String[] args) {
        NumOfDigits nd = new NumOfDigits();

        System.out.println("Number of digits are: " + nd.getNumOfDigits(0));
    }
}