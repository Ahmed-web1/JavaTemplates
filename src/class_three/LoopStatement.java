package class_three;

public class LoopStatement {
    public static void main(String[] args) {
        // for loop
        System.out.println("======= Increment for loop =======");
        for (int i = 1; i <= 25; i+=5){
            System.out.println("Iterative : " +i);
        }

        System.out.println("====== Decrement for Loop ======");
        int j = 20;
        for(;j > 0; j -= 4){
            System.out.println("Iterative : " +j);
        }

        String users[] = {"John", "Jane", "Thomas"};
        System.out.println("====== For Enhance Loop ======");
        for (String user : users) {
            System.out.println("User : " + user);
        }

        int[] marks = {90, 80, 70, 60, 50};
        System.out.println("====== For Enhance Loop with int array ======");
        for (int a : marks){
            System.out.println("Mark : " + a);
        }

    }
}
