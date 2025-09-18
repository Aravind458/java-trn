package Day4_Patterns;

public class Pattern1 {
    public void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Pattern1 sol = new Pattern1();
        sol.pattern(5);
    }
}