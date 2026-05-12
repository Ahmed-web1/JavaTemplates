package class_two;

public class TernaryOperator {
    public static void main(String[] args) {
        int age = 18;
        String result = (age >= 18) ? "You are eligible to vote" : "You are not eligible to vote";
        System.out.println(result);

        int statusCode = 201;
        String result2 = statusCode == 200? "Get API status code" : "Post API status code";
        System.out.println(result2);

        int amount = 1500;
        int discount = (amount > 1500) ? 100 : 0;
        System.out.println("Discount : " + discount);
    }
}
