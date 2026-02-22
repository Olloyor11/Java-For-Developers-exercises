package person;

public class PersonService {

    public int addPerson(Person person){
        if (person.getfName().isBlank()){
            throw  new IllegalArgumentException("First name can not be null");
        }

        return 1;
    }
}
