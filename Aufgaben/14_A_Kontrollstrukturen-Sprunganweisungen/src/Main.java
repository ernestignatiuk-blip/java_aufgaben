import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 01");
        // 01.  Check the program below and see what it does. It does the job, but not really very elegantly.
        //      Imagine, we would like to calculate the sum of n numbers (for example: 20).
        //      You would have to make more variables and write similar code over and over again.
        //      That code, to solve this simple problem, would get (unnecessary) large.

        //      Implement a while-loop, which calculates the sum of up to 20 numbers.


        // 1. Declare a variable `numbersToRead` and set it to 20.
        //    Declare another variable where you store the user input (i.e: userNumber).
        int numbersToRead = 20;
        int userNumber;
        int numbersRead = 0;
        int sum = 0;

        // 3. Implement a while-loop that continues until `numbersRead` is less than `numbersToRead`.
        //    The condition of the loop should be: while(true) { ... .
        //    The loop should run until either the user has input 20 numbers
        //    or the user stops it explicitly by entering 0; see next step.
        while (true) {
            // 4. Inside the loop:
            //    - Prompt the user to input a number.
            //      Tell the user that he can stop the program any time if the user inputs a "0" (number).
            int remaining = numbersToRead - numbersRead;
            System.out.println("Please input an integer. (0 to exit, " + remaining + " numbers remaining)");

            userNumber = scanner.nextInt();
            sum += userNumber;
            numbersRead++;
            if (userNumber == 0) {
                break;
            }
            if (numbersRead < numbersToRead) {
                continue;
            }
            break;
        }

        // 5. After the loop, print out the total sum of all input numbers and how many numbers have been given.
        System.out.println("You provided " + numbersRead + " numbers. The sum of those numbers are : " + sum);


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 02");
        // 02.  Write a program that repeatedly asks the user about their current life challenges or interests.
        //      The program should continue asking until the user decides to exit.

        // Your task:
        // 1. Create a Scanner object to read user input or use the already existing one from exercise 01.
        // 2. Implement a while loop that continues until the user enters "exit" (string).
        // 3. Inside the loop:
        //    - Inform the user they can exit the program by typing "exit".
        //    - Ask the user what is currently making their life difficult or what they like to do.
        //    - Read the user's input.
        //    - If the input is not "exit", respond with a message acknowledging their input.
        // 4. After the loop ends, print a message indicating that the user has exited the program.

        // Provide answers / reactions to at least 10 possible inputs. Provide a default answer for the rest.
        // Make sure that your comparisons ignore case (Meaning: It shouldn't matter if someone types "Money", "MONEY" or "money").

        // Solve this task without controlling a boolean, but with a break instead.

        Scanner textScanner = new Scanner(System.in);

        while (true) {
            System.out.println("What is currently making your life difficult or what do you like to do (type \"exit\" to quit)?");
            String usersLife = textScanner.nextLine();

            if (usersLife.equalsIgnoreCase("exit")) {
                break;
            }
            String response = switch (usersLife.toLowerCase()) {
                case "money" -> "Money can be good or bad!";
                case "traveling" -> "Traveling is amazing, though it can be expensive!";
                case "school" -> "School can be stressful, keep pushing through!";
                case "work" -> "Work takes a lot of time, don't forget to take a break";
                case "woman" -> "Stay hard";
                case "nothing" -> "Go and do sth, get your ... to the Gym";
                case "cars" -> "Ma men ur alrighttt";
                case "family" -> "real men, stay hard";
                case "job" -> "Money is everywhere, go and take yours!";
                case "body" -> "look at you in mirror, you are already the most beautiful";
                default -> usersLife + ". Uff, that's a tough one!";
            };
            System.out.println(response);
        }

        System.out.println("You have exited the program (Exercise 02)");


        // Sample output:
        // What is currently making your life difficult or what do you like to do (type "exit" to quit)?
        // Money
        // Money can be good or bad!
        // What is currently making your life difficult or what do you like to do (type "exit" to quit)?
        // Traveling
        // Traveling. Uff, that's a tough one!
        // What is currently making your life difficult or what do you like to do (type "exit" to quit)?
        // exit
        // You have exited the program (Exercise 02)


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 03");
        // 03.  Write a program that asks the user for numbers.
        //      If the number is negative, the program prints "Unsuitable number" and asks the user for a new number.
        //      If the number is zero, the program exits the loop.
        //      If the number is positive, the program prints the number to the power of two.
        //      Let the user know how to quit the program

        // Solve this task without controlling a boolean, but with a break instead.

        //      Sample output:
        //      Enter a number (0 to quit):
        //      5
        //      25
        //      Enter a number (0 to quit):
        //      -3
        //      Unsuitable number
        //      Enter a number (0 to quit):
        //      2
        //      4
        //      Enter a number (0 to quit):
        //      0
        //      Program ended. You entered 3 numbers. Sum of squares: 29

        int countEx3 = 0;
        int sumOfSquaresEx3 = 0;

        while (true) {
            System.out.println("Enter a number (0 to quit):");
            int number = scanner.nextInt();

            if (number < 0) {
                System.out.println("Unsuitable number");
                continue;
            }
            if (number == 0) {
                break;
            }
            int square = number * number;
            System.out.println(square);
            countEx3++;
            sumOfSquaresEx3 += square;
        }
        System.out.println("Program ended. You entered " + countEx3 + " numbers. Sum of squares: " + sumOfSquaresEx3);


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 04");
        // 04.  Write a program which asks the user for a number. If the user types 0, then the program exits.
        //      Calculate the sums of both, positive and negative numbers separately.
        //      Count how many times someone typed in a positive number.
        //      Count how many times someone typed in a negative number.
        //
        //      Calculate the total sum of the negative numbers and the positive numbers.
        //      Inform the user if the total sum is either negative, positive or zero and print the total sum of all

        //      Sample output:
        //      Type in a number (0=exit):
        //      5
        //      Type in a number (0=exit):
        //      -17
        //      Type in a number (0=exit):
        //      -3
        //      Type in a number (0=exit):
        //      7
        //      Type in a number (0=exit):
        //      50
        //      Type in a number (0=exit):
        //      0
        //      Calculating numbers first...
        //      The sum of the 3 positive numbers is: 62
        //      The sum of the 2 negative numbers is: -20
        //      The total sum is positive: 42

        int positiveSum = 0;
        int negativeSum = 0;
        int positiveCount = 0;
        int negativeCount = 0;

        while (true) {
            System.out.println("Type in a number (0=exit):");
            int input = scanner.nextInt();

            if (input == 0) {
                break;
            } else if (input > 0) {
                positiveSum += input;
                positiveCount++;
            } else {
                negativeSum += input;
                negativeCount++;
            }
        }

        int totalSum = positiveSum + negativeSum;
        System.out.println("Calculating numbers first...");
        System.out.println("The sum of the " + positiveCount + " positive numbers is: " + positiveSum);
        System.out.println("The sum of the " + negativeCount + " negative numbers is: " + negativeSum);

        if (totalSum > 0) {
            System.out.println("The total sum is positive: " + totalSum);
        } else if (totalSum < 0) {
            System.out.println("The total sum is negative: " + totalSum);
        } else {
            System.out.println("The total sum is zero: " + totalSum);
        }


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 05");
        // 05.  The following code below will run endlessly. Why?
        //      Can you fix it so, that it still has the same functionality, but will stop?

        int countingNumber = 0;

        while (countingNumber <= 10) {
            if (countingNumber == 5) {
                System.out.println("Skipping number 5...");
                countingNumber++;
                continue;
            }
            System.out.println("Number: " + countingNumber);
            countingNumber++;
        }


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 06");
        // 06.  Print squares with Conditions:
        //      Write a program that prints the squares of numbers from 1 to 20, but with the following conditions:
        //      - Skip numbers that are multiples of 3 (use continue for this)
        //      - Stop the loop if the square exceeds 200 (use break for this)
        //      Use a for loop, and make sure to use both continue and break statements.
        //      Calculate and print the sum of all odd squares (should be 365)

        int oddSquaresSum = 0;

        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue;
            }
            int square = i * i;
            if (square > 200) {
                break;
            }
            System.out.println(square);
            if (square % 2 != 0) {
                oddSquaresSum += square;
            }
        }
        System.out.println("Sum of odd squares: " + oddSquaresSum);


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 07");
        // 07.  Print Prime Numbers:
        //      Write a program that prints all prime numbers from 100 to 200.
        //      Make use, if possible, of continue/break to not iterating too much.
        //      Print the amount of prime numbers and the prime numbers.
        //      Also print the amount of non-prime numbers.

        System.out.print("Prime numbers from 100 to 200: ");
        int primesCounter = 0;
        int nonPrimesCounter = 0;

        for (int n = 100; n <= 200; n++) {
            boolean isPrime = true;
            for (int d = 2; d * d <= n; d++) {
                if (n % d == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (!isPrime) {
                nonPrimesCounter++;
                continue;
            }
            System.out.print(n + " ");
            primesCounter++;
        }

        System.out.println("\nTotal numbers: " + (primesCounter + nonPrimesCounter) + ".");
        System.out.println("Number of non-prime numbers: " + nonPrimesCounter);
        System.out.println("Number of prime numbers: " + primesCounter);


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 08");
        // 08.  Find a Divisor:
        //      Write a program to find the smallest divisor of a given number.
        //      Use a loop and the break statement to exit the loop, when the first divisor is found.
        //      Start iteration with 2 (otherwise, every number would be divisible by 1).

        //      Example output:
        //      The smallest divisor of 1337 is: 7

        int number = 1337;
        int smallestDivisor = 1;

        for (int i = 2; i <= number; i++) {
            if (number % i == 0) {
                smallestDivisor = i;
                break;
            }
        }

        System.out.println("The smallest divisor of " + number + " is: " + smallestDivisor);


        //--------------------------------------------------------------------------------------------------------------
        System.out.println("Exercise 09");
        // 09.  Greatest Common Divisor (GCD)
        //      Implement a program to find the largest common divisor (GCD) of two numbers.
        //      Use a loop and the break statement to exit the loop when the GCD is found.
        //      Hint: Start your loop from the smaller number down to 1.

        //      Example output:
        //      The Greatest Common Divisor (GCD) of 24 and 36 is: 12

        int number1Ex9 = 24;
        int number2Ex9 = 36;

        int gcd = 1; // GCD for the above numbers would be 12.

        int min = number1Ex9 < number2Ex9 ? number1Ex9 : number2Ex9;
        for (int i = min; i >= 1; i--) {
            if (number1Ex9 % i == 0 && number2Ex9 % i == 0) {
                gcd = i;
                break;
            }
        }

        System.out.println("The Greatest Common Divisor (GCD) of " + number1Ex9 + " and " + number2Ex9 + " is: " + gcd);
    }
}