package exercises;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileExerciseReadWithoutHeader {
    static void main() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("src/data.csv"));

            String skipHeader = reader.readLine();

            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}
