package class_seven;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListTest {
    public static void main(String[] args) {
        List<String> testCases = new ArrayList<>();

            //add
            testCases.add("Login Test");
            testCases.add("Payment Test");
            testCases.add("Search Test1");
            testCases.add("Search Test2");
//            System.out.println(testCases.get(1));

//            for (String str : testCases) {
//                System.out.println(str);
//            }

            //remove
            testCases.remove("Payment Test");
            testCases.add("Logout Test");

            //get
            System.out.println(testCases.get(1));

            List<String> smokeTests = Arrays.asList("Registration Test, Profile Test");

            //addAll

            testCases.addAll(1,smokeTests);
            for (String str : testCases) {
                System.out.println(str);
            }

    }
}
