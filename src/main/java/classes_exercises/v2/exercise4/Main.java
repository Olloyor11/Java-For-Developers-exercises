package classes_exercises.v2.exercise4;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scan = new Scanner(System.in);

        System.out.println("What is your name? ");
        String name = scan.nextLine();
        System.out.println("What is your date of birth? ");
        String birthdate = scan.nextLine();
        System.out.println("What is your e-mail address? ");
        String eMail = scan.nextLine();

        Person person = new Person(name,eMail, LocalDate.parse(birthdate));

        Questionnaire questionnaire = new Questionnaire("Java Quiz");
        questionnaire.addQuestion(new Question("What is the difference between a class and an object?"));
        questionnaire.addQuestion(new Question("What does the static keyword mean in Java?"));
        questionnaire.addQuestion(new Question("What is the difference between an array and an ArrayList?"));
        questionnaire.addQuestion(new Question("What is a constructor and why do we use it?"));
        questionnaire.addQuestion(new Question("What is the difference between private and public?"));
        questionnaire.addQuestion(new Question("What does the this keyword mean in Java?"));
        questionnaire.addQuestion(new Question("What is inheritance in Java?"));
        questionnaire.addQuestion(new Question("What is the difference between == and .equals()?"));
        questionnaire.addQuestion(new Question("What is a NullPointerException and when does it occur?"));
        questionnaire.addQuestion(new Question("What is the difference between LocalDate and LocalDateTime?"));

        for (int i = 0; i < questionnaire.getQuestionCount(); i++) {
            System.out.println(questionnaire.getQuestions()[i].getQuestionText());
            String answer = scan.nextLine();
            questionnaire.getQuestions()[i].setAnswer(answer);
        }
        FileManager.saveToFile(person, questionnaire);
        System.out.println("Thank you " + name + "! Your answers have been saved.");



    }

}
