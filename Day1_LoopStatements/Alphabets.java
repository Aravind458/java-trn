package Day1_LoopStatements;

public class Alphabets {
    
    public static void main(String[] args) {
        for(char ch='A', ch2='z';ch<='Z' && ch2>='a';ch++,ch2--){
            System.out.println(ch+" "+ch2);
        }
    }
}