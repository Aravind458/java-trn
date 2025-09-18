package Day5_Methods;

public class PowerofANumber {
    public static int power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }
    public static void main(String[] args) {
        int n = 4;
        int exp = 3;
        System.out.println(power(n, exp));
    }
}
