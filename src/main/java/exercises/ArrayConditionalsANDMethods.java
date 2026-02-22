package exercises;

public class ArrayConditionalsANDMethods {
    static void main() {

        System.out.println(reversedString("hello I am dev"));
        System.out.println(correctingString("    am       igo s code  "));

        String[] array1 = {};
        String[] array2 = {"hello", "ola", "bye", "ciao"};
        String[] array3 = {"hello", "hello", "ola", "bye", "ciao"};
        String[] array4 = {"hello", "bingo", "ola", "bye", "ciao"};

        System.out.println("Longest string in array1: \"" + longestArray(array1) + "\"");
        System.out.println("Longest string in array2: \"" + longestArray(array2) + "\"");
        System.out.println("Longest string in array3: \"" + longestArray(array3) + "\"");
        System.out.println("Longest string in array4: \"" + longestArray(array4) + "\"");


    }

    public static String reversedString (String string){

        if (string == null){
            return string;
        }
        String reversed = " ";

        for (int i = string.length() - 1; i >= 0 ; i--) {
            reversed = reversed + string.charAt(i);

        }
       return reversed;
    }

    // -------------------------------------------------------------

    public static String correctingString(String string){

        StringBuilder stringBuilder = new StringBuilder();
       for (char c : string.toCharArray()){
           if (c != ' '){
               stringBuilder.append(c);
           }
        }
       stringBuilder.replace(0,1,stringBuilder.substring(0,1).toUpperCase());
       return String.valueOf(stringBuilder);
    }

    // -------------------------------------------------------------

    public static String longestArray(String[] array){
        String longest = "";
        for (int i = 0; i < array.length ; i++) {
            if (array[i].length() > longest.length()){
                longest = array[i];
            }



        }
        return longest;
    }




}
