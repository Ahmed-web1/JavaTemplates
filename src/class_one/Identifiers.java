package class_one;

public class Identifiers {
    public static void main(String[] args) {
        System.out.println("Identifiers examples in Java");

//      Rule 1: Identifiers can contain letters (A–Z, a–z), digits (0–9), underscore (_) and dollar sign ($)
        int myVariable = 10;
        String my_String = "Hello World";
        double $Price = 100;

//      Rule 2: Cannot Start with a Digit(0-9), Spaces are not allowed
//        int 1value = 10; // Invalid
        int value1 = 10; // Valid

//        int total value = 100; // Invalid
        int totalValue = 100;  // Valid

//      Rule 3: Keywords are not allowed

//        String void = "error"; // Invalid
        String Login_test ="Login test"; // Valid

//      Rule 4: Java Identifiers are Case-Sensitive

        int num = 5;
        int Num = 10;

        String testcase = "Login with valid username & password";
        String Testcase = "Login with valid username & password";


        System.out.println("Integer: " +myVariable);
        System.out.println("String: " +my_String);
        System.out.println("Double: " +$Price);
        System.out.println("Integer: " +value1);
        System.out.println("Integer: " +totalValue);
        System.out.println("String: " +Login_test);
        System.out.println("Double: " +Testcase);




    }
}
