package exercises;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Dates {
    static void main() {
        LocalDate date = LocalDate.now();
        LocalDateTime time = LocalDateTime.now();

        LocalDate myBirthDay = LocalDate.of(2000,01,01);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("DD.MM.yyyy");
        System.out.println("Local date: " + date);
        System.out.println("Local Date and Time: " + time);
        System.out.println("My Birthday date: " + myBirthDay.format(dateTimeFormatter));
        System.out.println("After 100 days from my birthday: " + myBirthDay.plusDays(100));

        int age = calculateAge(myBirthDay);
        System.out.println("My age is: " + age);


    }
    private static int calculateAge(LocalDate date){

        LocalDate currentDate = LocalDate.now();
        LocalDate dateOfBirth = date;
        Period period = Period.between(dateOfBirth, currentDate);
        int years = period.getYears();

        return years;
    }
}
