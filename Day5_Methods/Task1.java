
package Day5_Methods;
// Situation: You run a small business that sells handmade soaps and candles.
// You want to create gift boxes that contain equal numbers of soaps and candles without any leftovers.
// You have 36 soaps and 60 candles. 
// You want to pack them into gift boxes such that:
// -Each box has the same number of soaps.
// -Each box has the same number of candles.
// -No items are left behind.
// Goal: Find the maximum number of gift boxes you can make.
public class Task1 {
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b); 
    }
    public static void main(String[] args) {
        int soaps = 36;
        int candles = 60;
        int maxBoxes = gcd(soaps, candles);
        System.out.println("Maximum number of gift boxes: " + maxBoxes);
        System.out.println("Each box will have " + (soaps / maxBoxes) + " soaps and "+ (candles / maxBoxes) + " candles.");
    }
}

