package exercises;

import java.util.Random;
import java.util.Scanner;

public class ScannerEx4Joking {
    static void main() {

        String[] jokes = {
                " I told my wife she was drawing her eyebrows too high. She looked surprised",
                "What do you call a fake noodle? An impasta.",
                "I'm reading a book about anti-gravity. It's impossible to put down.",
                "Why don't scientists trust atoms? Because they make up everything.",
                "What do you call a bear with no teeth? A gummy bear.",
                "I used to hate facial hair, but then it grew on me.",
                "Why did the scarecrow win an award? He was outstanding in his field.",
                "What do you call a dog that does magic? A Labracadabrador.",
                "I told my computer I needed a break. Now it won't stop sending me Kit-Kat ads.",
                "Why don't eggs tell jokes? They'd crack each other up."
        };

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.print("Do you want to hear a joke: (Yes/No) :");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("no")){
                System.out.println("Come here when you wanna hear some jokes again ;) ");
                break;
            } else if (answer.equals("yes")) {
                int randomNumber = random.nextInt(9);
                System.out.println(jokes[randomNumber]);

            }
        }


    }
}
