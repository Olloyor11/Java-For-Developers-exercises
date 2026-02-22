package exercises;

public class ExceptionHandling {
    static void main(String[] args) {

        args = new String[]{"12 agSga 3 dfgadsg", "akjdka 12 "};

        int value = 0;
        StringBuilder nonInteger = new StringBuilder();

        for (String arg : args) {
            String[] str = arg.trim().split("\\s+");
            for (String s : str){
                try {
                    int nums = Integer.parseInt(s);
                    value += nums;
                }catch (NumberFormatException e){
                    if (nonInteger.length() > 0){
                        nonInteger.append(", ");
                    }
                    nonInteger.append(s);
                }

            }


        }

        System.out.println("sum = " + value);

        if (nonInteger.length() > 0){
            System.out.println("these are non integer : " + nonInteger);
        }


        try {
            int res = 10 / 0;
            System.out.println(res);

        } catch (ArithmeticException e) {
            System.out.println("can not divide by 0");

        }


    }
}
