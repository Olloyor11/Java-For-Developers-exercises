package classes_exercises.v2.exercise4;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    public static void saveToFile(Person person, Questionnaire questionnaire){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(person.getName().replace(" ", "_") + ".txt"))) {
            writer.write("Name: " + person.getName());
            writer.newLine();

            for (int i = 0; i < questionnaire.getQuestionCount(); i++) {

                writer.write("Question ID: " + questionnaire.getQuestions()[i].getId().toString());
                writer.newLine();
                writer.write("Question Text: " + questionnaire.getQuestions()[i].getQuestionText());
                writer.newLine();
                writer.write("Question answer: " + questionnaire.getQuestions()[i].getAnswer());
               writer.newLine();


            }
        } catch (IOException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }

    }
}
