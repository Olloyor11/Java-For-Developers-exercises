package exercises;

import exercises.email.EmailValidator;

public class Main {
    static void main() {
        EmailValidator validator = new EmailValidator();
        String str = "olloyors@mail.ru";
        System.out.println(validator.validation(str));
    }
}
