import person.Person;

public class Main {

    static{
        System.out.println("static block in maain");
    }

    static void main() {

        new Person();
        System.out.println();
        new Person();
        System.out.println();
        System.out.println(Person.count);




//        cat.Cat sheila1 = new cat.Cat("Sheila", 1, "black");
//        System.out.println(sheila1);
//
//        cat.Cat sheila2 = new cat.Cat("Sheila", 1,"black");
//        System.out.println(sheila2);
//
//        System.out.println(sheila1.equals(sheila2));
//        System.out.println(sheila1 == sheila2);
//
//        cat.Cat[] cats ={sheila1,sheila2};
//        person.Person alex = new person.Person("Alex",
//                "Montana",person.Gender.MALE, cats);
//
//        System.out.println(alex);
//
//        System.out.println(person.Person.count);
    }
}

