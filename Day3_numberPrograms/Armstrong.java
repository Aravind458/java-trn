public class Armstrong {
    private int count(int n){
        int digits = (int) (Math.log10(n)+1);
        return digits;
    }

    public boolean isArmstrong(int n){
        int countNumbers = count(n);
        int sum = 0;
        int copy = n;
        while(n>0){
            int d = n % 10;
            sum += Math.pow(d, countNumbers);
            n/=10; 
        }

        if(sum == copy){
            return true;
        }
        return false;
    }
    public static void main(String[] args){
        int n = 370;
        Armstrong sol = new Armstrong();
        boolean ans = sol.isArmstrong(n);
        if(ans){
            System.out.println(n+" is an Armstrong Number");
        }else{
            System.out.println(n + " is not an armstrong number");
        }
    }
}