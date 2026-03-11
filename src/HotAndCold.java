import java.util.Scanner;
import java.util.Random;

public class HotAndCold {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        int randomValue = rand.nextInt(1, 101);
        System.out.println("Welcome to Hot and Cold game!");

        checkNum(randomValue, sc);

    }
    public static void checkNum(int randomValue, Scanner sc) {

        int tries = 0;
        int n = 0;
        do {
            tries++;
            System.out.println("Guess the number between 1 and 100: ");
            n = sc.nextInt();


            if (n > randomValue) {
                System.out.println("Your number is greater");
            } else if (n < randomValue) {
                System.out.println("Your number is lesser");
            } else {
                System.out.println("You won!");
                System.out.printf("You spent %d attempts!", tries);
            }
        } while (n != randomValue && tries != 7);
        if (n != randomValue) {
            System.out.printf("0 attempts left. Secret number was %d !", randomValue);
        }

    }
}