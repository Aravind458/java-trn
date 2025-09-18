package Day5_Methods;

public class CountNumberOfDigits {
    // public static int count(int n) {
    //     if (n == 0) {
    //         return 0;
    //     }
    //     return  1+count(n / 10);
    // }
    // public static void main(String[] args) {
    //     System.out.println(count(10));
    // }


    public static int countDigits(int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 10) {
            return 1; 
        }
        return 1 + countDigits(n / 10); 
    }
    public static void main(String[] args) {
        int number = 12;
        int result = countDigits(number);
        System.out.println("The number of digits in " + number + " is: " + result);
    }
    
}

