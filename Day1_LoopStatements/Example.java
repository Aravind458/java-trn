package Day1_LoopStatements;

public class Example {
    int nonstaticvar=10;
    static int staticvar=20;

    public Example(){
        System.out.println("Constructor is called");
    }
    static void add(int a,int b){
        System.out.println(a+b);
    }
    void sub(int a ,int b){
        System.out.println(a-b);
    }
    {
        System.out.println("This is non static initializer");
    }
    static {
        System.out.println("static initializer executed");
    }

    public static void main(String[] args) {
        System.out.println(Example.staticvar);

        Example p=new Example();
        System.out.println(p.nonstaticvar);

        add(2,3);
        p.sub(6, 2);
    }
}