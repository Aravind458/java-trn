package Day4_Patterns;

public class Pattern2 {
    public void pattern2(int n) {
        for(int i = 1; i < n; i++){
            for(int j = 1; j < n; j++){
                if(i == 1 || j == 1 || i == n-1 || j == n-1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int N = 5;
        Pattern2 sol = new Pattern2();
        sol.pattern2(N);
    }
}