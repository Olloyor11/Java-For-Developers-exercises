package exercises;

public class Conditionals {
    static void main() {
        int num = 23;
        int num1 = 45;

        if (num == num1){
            System.out.println(true);
        }else
            System.out.println(false);

        System.out.println("--------------------------------");

        String  s = "Hello";
        String e = "Hello";

        if (s == e){
            System.out.println("equal");
        }

        System.out.println("--------------------------------");

        String str = new String("hello");
        String str1 = new String("hello");

        if (str.equals(str1)){
            System.out.println("equal strings");
        }else
            System.out.println("not equal");

        System.out.println("--------------------------------");

        int nums1 = 67;
        int nums2 = 42;
        int nums3 = 89;

        if (nums1 > nums2 && nums1 < nums3){
            System.out.println("nums1 is greater than nums2 but less than nums3");
        }else {
            System.out.println("not correct");
        }

        System.out.println("--------------------------------");

        if (nums1 < nums2 || nums1 < nums3){
            System.out.println("print this if nums1 is greater than nums2 but less than nums3");
        }else {
            System.out.println(" it is wrong");
        }

        System.out.println("--------------------------------");

        String s1 = "hello";
        char c = 'h';

        char stringsChar = Character.toLowerCase(s1.charAt(0));
        char letter = Character.toLowerCase(c);

        if (letter == stringsChar ){
            System.out.println("they are equal");
        }else {
            System.out.println("they are not equal");
        }

        System.out.println("--------------------------------");

        String word = "Developer";
        char oneLetter = 'g';

        char loweredLetter = Character.toLowerCase(oneLetter);

        for (int i = 0; i < word.length(); i++) {
            char wordIntoChar = Character.toLowerCase(word.charAt(i));
            if(wordIntoChar == loweredLetter){
                System.out.println("found the letter");
                break;

            }else {
                System.out.println("not found");
                break;
            }



        }
        
        
        System.out.println("--------------------------------");

        for (int i = 0; i <=20 ; i++) {
            if (i % 2 == 0){
                System.out.println(i);
            }
            
        }
    }

}
