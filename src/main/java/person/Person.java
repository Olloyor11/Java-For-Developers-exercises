package person;

import cat.Cat;

import java.util.Arrays;
import java.util.Objects;

public class Person {

    static {
        System.out.println("Start of the static block");
        System.out.println("this is end of the static block");
    }



    public static int count;

    private String fName;
    private String lName;
    private Gender gender;


    {
        System.out.println("instance initializer");
        count++;
    }

    public Person() {
        System.out.println("Default constructor");
    }

    public Person(Gender gender, String lName, Cat[] cats) {
        this.gender = gender;
        this.lName = lName;
        this.cats = cats;
    }



    private Cat[] cats;

    public Person(String fName, String lName, Gender gender, Cat[] cats) {
        this.fName = fName;
        this.lName = lName;
        this.gender = gender;
        this.cats = cats;

    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Cat[] getCats() {
        return cats;
    }

    public void setCats(Cat[] cats) {
        this.cats = cats;
    }

    @Override
    public String toString() {
        return "person.Person{" + "fName='" + fName + '\'' + ", lName='" + lName + '\'' + ", gender=" + gender + ", cats=" + Arrays.toString(cats) + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(fName, person.fName) && Objects.equals(lName, person.lName) && gender == person.gender && Objects.deepEquals(cats, person.cats);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fName, lName, gender, Arrays.hashCode(cats));
    }
}

