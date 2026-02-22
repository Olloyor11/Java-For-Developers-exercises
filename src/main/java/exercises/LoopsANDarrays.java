package exercises;

import java.util.Arrays;

public class LoopsANDarrays {
    static void main() {


        int[] array = new int[3];

        for (int i = 0; i < array.length; i++) {
            array[i] = 4;
        }
        array[1] = 7;


        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        System.out.println("--------------------------------");

        String[] strings = new String[]{"a","b","c","d"};
        String[] stringArrays = strings;
        String[] newArray = Arrays.copyOf(strings, 4);

        newArray[1] = "z";

        System.out.println(Arrays.toString(newArray));

        System.out.println("---------------------------");

        for (int i = 0; i < strings.length; i++) {
        }
        stringArrays[0] = "z";

        for (String str1 : stringArrays){
            System.out.println(str1);
        }

        System.out.println("------------------------------");

        for (String str : strings){
            System.out.println(str);
        }

        System.out.println("------------------------------");

        for (int i = 0; i < 10; i++) {
            System.out.println(i);

        }

        System.out.println("------------------------------");

        for (int j = 10; j >=0 ; j--) {
            System.out.println(j);

        }

        System.out.println("------------------------------");

        int[] numArray = new int[10];
        for (int i = 0; i < 10; i++) {
            numArray[i] = i;

        }
        for (int i = 0; i < numArray.length; i++) {
            System.out.println(numArray[i]);

        }

        System.out.println("------------------------------");

        int [] nNumbers = new int[]{1,2,3,4,5,6,7,8,9};
        int sum = 0;
        for (int i = 0; i < nNumbers.length + 1; i++) {
            sum += i;

        }
        System.out.println(sum);

        System.out.println("------------------------------");


        String[] strArray = new String[]{"i", "sure", "do", "love", "bees"};

        for (int i = 0; i < strArray.length; i++) {
            strArray[i] = strArray[i].toUpperCase();

        }
        for (String str : strArray){
            System.out.println(str);
        }

        System.out.println("------------------------------");

        String[] strArray1 = new String[]{"i", "sure", "do", "love", "bees"};

        for (int i = 0; i < strArray1.length; i++) {
        String first = strArray1[i];

        strArray1[i] = Character.toUpperCase(first.charAt(0) ) + first.substring(1);

        }

        for (String one : strArray1){
            System.out.println(one);
        }

        System.out.println("--------------------------------");

        String[] content = {"you", "are", "how", "hello"};

        for (int i = content.length -1; i >=0 ; i--) {
            System.out.println(content[i]);

        }

        System.out.println("--------------------------------");

        String input = "0.90, 1.00, 9.00, 8.78, 0.01";
        double result = 0;
        String[] numbers = input.split(", ");

        for (int i = 0; i < numbers.length; i++) {

            result += Double.parseDouble(numbers[i]);

        }
        System.out.println(result);

        System.out.println("--------------------------------");









    }

}