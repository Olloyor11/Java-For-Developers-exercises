package classes_exercises.v2;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    static void main() {

        List<Person> personList = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("src/data.csv"));

            String skippingHeader = reader.readLine();

            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.trim().split(",");
                int id = Integer.parseInt(fields[0]);
                String firstName = fields[1];
                String lastName = fields[2];
                String email = fields[3];
                String gender = fields[4];

                Person person = new Person(id, firstName,lastName,email,gender);
                personList.add(person);


            }
            reader.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}

