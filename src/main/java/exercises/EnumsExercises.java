package exercises;

public class EnumsExercises {
    static void main() {
        TshirtSize size = TshirtSize.M;
        System.out.println(size);

        System.out.println("------------------------------------");

        TshirtSize[] sizes = TshirtSize.values();
        for (TshirtSize sz : sizes) {
            String lowerCase = sz.toString().toLowerCase();
            String loweredCase = sz.name().toLowerCase();
            System.out.println(lowerCase);
            System.out.println(loweredCase);


        }
    }
}