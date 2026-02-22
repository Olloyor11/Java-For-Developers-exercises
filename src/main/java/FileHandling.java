import java.io.*;
import java.util.Scanner;

public class FileHandling {
    static void main() {
        File file = createFile("src/foo.txt");
        writeFile(file, true);


        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext()){
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }

    private static void writeFile(File file, boolean append) {
        try {
            FileWriter fileWriter = new FileWriter(file, append);
            PrintWriter printWriter = new PrintWriter(fileWriter);


            printWriter.println("Hello");
            printWriter.println(" ");
            printWriter.println("Amigos");

            printWriter.flush();
            printWriter.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

    private static File createFile(String path) {
        try {
            File file = new File(path);


            if (!file.exists()) {
                file.createNewFile();

            }
            return file;


        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new IllegalStateException(e);

        }
    }
}