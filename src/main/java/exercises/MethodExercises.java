package exercises;

public class MethodExercises {
    static void main() {
        String inputString = "hello world";
        String capitalizedString = firstLetter(inputString);
        System.out.println(capitalizedString);


        String sentence = "Hello, this is a sample sentence.";

        int wordCount = sumOfWords(sentence);
        System.out.println("The sentence contains " + wordCount + " words.");

    }

    public static int sumOfNums(int num1, int num2){
        int result = num1 + num2;
        return result;
    }

    public static int negativeNum(int num){
        return -num;
    }

    public static boolean equality(int number1, int number2){
        return number1 == number2;

    }
    public static String firstLetter(String str){

        String first = str.substring(0,1).toUpperCase();
        String second = str.substring(1);

        String whole = first.concat(second);

        return whole;
    }

    public static int numberOfStr(String[] array){

       int sum = array.length;
       return sum;

    }

    public static int sumOfWords(String sentence){

        int sum = sentence.split("\\s+").length;
        return sum;
    }
}
