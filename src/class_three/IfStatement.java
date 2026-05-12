package class_three;

public class IfStatement {
    public static void main(String[] args) {

        // Simple If
        int age = 20;
        if(age >= 18){
            System.out.println("You are eligible to vote.");
        }

        // if-else
        System.out.println("========= if else ========");
        int number = 80;
        if(number > 40){
            System.out.println("Pass");
        } else{
            System.out.println("Fail");
        }

        // if -else if -else
        System.out.println("======== if -else if -else ========");
        int marks = 70;
        if(marks > 90 && marks <= 100){
            System.out.println("Grade A+");
        } else if(marks >= 80 && marks < 90){
            System.out.println("Grade B");
        } else if(marks > 70 && marks < 80){
            System.out.println("Grade C");
        } else if(marks >= 60 && marks < 70){
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }

        // nested if
        int age2 = 20;
        if(age2 >= 20){
            System.out.println("You are eligible to vote");
            if(age2 >= 21){
                System.out.println("You are also eligible to get married");
            } else {
                System.out.println("You are not eligible to get married");
            }
        } else {
            System.out.println("You are not eligible to vote");
        }
    }
}
