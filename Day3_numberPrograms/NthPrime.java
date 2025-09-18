import java.util.Scanner;
public class NthPrime {
        static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int count = 0, num = 1, prime = 2;
        while (count < n) {
            num++;
            if (isPrime(num)) {
                count++;
                prime = num; // store the latest prime
            }
        }
        System.out.println("The " + n + "th prime number is: " + prime);
    }
}
