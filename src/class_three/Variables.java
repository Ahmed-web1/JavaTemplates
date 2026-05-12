package class_three;

public class Variables {

    String name = "Ahmed";
    int mark;
    static int number = 60;

    public void method_one(){
        int a = 40;
        System.out.println("Local Variable " +a);
        System.out.println("Instance variable name : " +name);
        System.out.println("Static variable name : " +number);
    }

    public static void main(String[] args) {
        int x = 70;
        System.out.println(x);
    }

}
