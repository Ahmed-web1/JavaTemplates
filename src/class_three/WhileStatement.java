package class_three;

public class WhileStatement {
    public static void main(String[] args) {
        // while loop
        System.out.println("======= While Loop =======");
        int i = 1;
        while (i <= 10){
            System.out.println("while loop iterative : " +i);
            i += 2;
        }

        // do-while loop
        System.out.println("======= Do-While Loop =======");
        int j = 25;
        do {
            System.out.println("do while iterative : " + j);
            j -= 5;
        } while (j > 0);
    }
}
