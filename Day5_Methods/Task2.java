package Day5_Methods;
// Story: You’re organizing a local festival and need to hang two different lengths of decorative ribbon across the main street.
// You want to cut both ribbons into equal-length pieces without wasting any material.

// Ribbon A: 84 meters
// Ribbon B: 36 meters

// You want the longest possible equal length for each piece.
public class Task2 {
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;  
        }
        return gcd(b, a % b);  
    }
    public static void main(String[] args) {
        int ribbonA = 84;
        int ribbonB = 36;
        int maxLength = gcd(ribbonA, ribbonB);
        System.out.println("The longest possible equal length for each piece: " + maxLength + " meters");
    }
}
