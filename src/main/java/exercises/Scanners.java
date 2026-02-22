package exercises;

import java.util.Scanner;
import java.util.Random;

public class Scanners {
    static void main() {


        Scanner scanner = new Scanner(System.in);

        if (primeNumber(scanner)) {
            System.out.println("It is prime number");
        } else {
            System.out.println("it is not a prime number");
        }

        System.out.println("------------------------------------------");

        System.out.print("Input String to make it uppercase: ");
        String input = scanner.next();
        System.out.println("Output : " + input.toUpperCase());

        System.out.println("------------------------------------------");

        numbersEvenOrOdd(scanner);

        System.out.println("---------------------------------------------");


    }

    public static void numbersEvenOrOdd(Scanner scan) {
        System.out.print("Enter a number (this checks if it is odd or even): ");
        Integer num = scan.nextInt();


        while (num != null) {
            if (num % 2 == 0 && num != 0) {
                System.out.println("it is even number");
                break;
            } else if (num == 0) {
                System.out.println("it is 0");
                break;
            } else {
                System.out.println("it is odd");
                break;
            }
        }

    }

    public static boolean primeNumber(Scanner scanner) {
        System.out.print("Enter a number (prime or not): ");
        int nums = scanner.nextInt();


        if (nums <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(nums); i++) {
            if (nums % i == 0) {
                return false;
            }

        }
        return true;
    }


}
