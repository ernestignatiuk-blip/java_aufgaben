public class Main {
    public static void main(String[] args) {

        //--------------------------------------------------------------------------------------------------------------
        // Solve the following exercises __only__ with for-loops
        // Exercise 01-05 are similar to the while-exercises, just with a for instead of a while-loop.
        //--------------------------------------------------------------------------------------------------------------

        //--------------------------------------------------------------------------------------------------------------
        /*System.out.println("Exercise 01");
        // 01.  Consider the following code:
        //      Do not run this code immediately!
        //
        //      for (int iteratorEx1 = 0; iteratorEx1 < 10; ) {
        //          System.out.println("iteratorEx1:" + iteratorEx1 + " ");
        //      }
        //
        //      Questions to consider:
        //      1. What would happen if you ran this code as is?
        //      It results in an infinite loop, continuously printing iteratorEx1:0 because the condition is always true.
        //      2. Why does this behavior occur?
        //     The update/increment section in the for loop header is empty (iteratorEx1++ is missing), so the variable never changes.
        //      3. How can you modify the code to achieve the desired output:
        //         i:0 i:1 i:2 i:3 i:4 i:5 i:6 i:7 i:8 i:9
        for (int iteratorEx1 = 0; iteratorEx1 < 10; iteratorEx1++) {
            System.out.print("i:" + iteratorEx1 + " ");
        }


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 02");
        // 02.  Using for loops, print each task and its numbers to the console (all numbers inclusive):
        //      02-01. 0 to 100
        for (int a = 0; a <= 100; a++){
            System.out.println("a " + "= "+ a);
        }
        //      02-02. 42 to 100
        for (int b = 42; b <= 100; b++){
            System.out.println("b " + "= " + b);
        }
        //      02-03. 42 to 123
        for (int c = 42; c <= 123; c++){
            System.out.println("c = " + c);
        }
        //      02-04. Even numbers (0, 2, 4, ...) from 0 to 10
        for (int d = 0; d <= 10; d += 2){
            System.out.println("d = " + d);
        }
        //      02-05. Odd numbers (1, 3, 5, ...) from 0 to 10
        for (int f = 1; f <= 10; f += 2){
            System.out.println("f = " + f);
        }
        //      02-06. -10 to 20
        for (int g = -1; g <= 20; g++){
            System.out.println("g = " + g);
        }
        //      02-07. 35 to 0 (descending)
        for (int h = 35; h >= 0; h--){
            System.out.println("h = " + h);
        }
        //      02-08. 15 to -20 (descending)
        for (int i = 15; i >= -20; i--){
            System.out.println("i");
        }
        //      02-09. Even numbers from 10 to -10 (descending)
        for (int j = 10; j >= -10; j -= 2){
            System.out.println("j = " + j);
        }
        //      02-10. Odd numbers from 10 to -10 (descending)
        for (int k = 11; k >= -10; k -= 2){
            System.out.println("k = " + k);
        }


        //--------------------------------------------------------------------------------------------------------------
        */System.out.println("Exercise 03");
        // 03.  Calculate the sum of all numbers from 0-100 (both inclusive). Print it to the console.

        int forSum_03 = 0;

        // Your code here
        for (int i = 0; i <= 100; i++) {
            forSum_03 += i;
        }

        System.out.println(forSum_03); // Should be 5050

        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 04");
        // 04.  Calculate the sum of all even numbers from 0-100 (both inclusive). Print it to the console.

        int forSum_04 = 0;

        // Your code here
        for (int ii = 0; ii <= 100; ii += 2){
            forSum_04 += ii;
        }

        System.out.println(forSum_04); // Should be 2550

        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 05");
        // 05.  Calculate the sum of all odd numbers from 0-100 (both inclusive). Print it to the console.

        int forSum_05 = 0;

        // Your code here
        for (int iii = 1; iii <= 100; iii += 2){
            forSum_05 += iii;
        }

        System.out.println(forSum_05); // Should be 2500

    }
}