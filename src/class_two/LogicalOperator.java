package class_two;

public class LogicalOperator {
    public static void main(String[] args) {
        int number1 = 1000, number2 = 400;
        number2 = number1 + number2;
        number1 = number2 - number1;

        System.out.println((number1 > number2 && number1 != number2));
        System.out.println((number1 > number2 || number1 != number2  && number1 < number2));
        System.out.println( !(number1 > number2 || number1 != number2));
    }
}
