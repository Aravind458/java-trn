public class Program1 {
    int nonstaticvar=10;
    static int staticvar=20;
    public Program1(){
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
        System.out.println(Program1.staticvar);

        Program1 p=new Program1();
        System.out.println(p.nonstaticvar);

        add(2,3);
        p.sub(6, 2);
    }
}