package class_two;

public class RelationalOperator {
    public static void main(String[] args) {
        int number1 = 100, number2 = 120;

        number1 = number1 + number2;
        System.out.println("number > number2: " + (number1 > number2));

        number2 = number1 - number2; // 220, 120
        System.out.println("number < number2: " + (number1 < number2));

        number1 = number1 * number2;
        System.out.println("number >= number2: " + (number1 >= number2));

        number1 = number1 / number2; // 220, 120
        System.out.println("number <= number2: " + (number1 <= number2));

        number1 = number1 % number2;
        System.out.println("number1 == number2: " + (number1 == number2));
        System.out.println("number1 != number2: " + (number1 != number2));


    }
}
