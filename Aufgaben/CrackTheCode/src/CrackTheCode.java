import java.util.Objects;
import java.util.Scanner;
import java.util.Random;
public class CrackTheCode {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let's play the 'Crack the code' game!");

        System.out.println("The computer will give you a random secret Code, you must guess it!");

        System.out.println("Are you ready? " + "If so, print yes to the console.");
        String userdecision = scanner.nextLine();
        if (Objects.equals(userdecision, "yes")){
            System.out.println("We begin");
            Random random = new Random();
            int laenge = random.nextInt(2) + 3;

            String secretCode = "";
            for (int i = 0; i < laenge; i++) {
                int zahl = random.nextInt(10);
                secretCode += zahl;
            }
            System.out.println("The secret code has " + laenge + " digits.");
            System.out.println("You have 11 attemps to guess the secret number!");
            final int GUESSES = 11;
        } else {
            System.out.println("So get out!");
        }

    }
}
