public class PrmeNumber{
    public static boolean Isprime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int num = 6;
        System.out.println(Isprime(num));
    }
}