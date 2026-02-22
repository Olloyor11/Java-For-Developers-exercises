package exercises.email;

public class EmailValidator {

    public boolean validation(String email){
        if (!email.contains("@")){
            return false;
        }
        return true;

    }
}
