package cat;

import java.util.Objects;

public class Cat {
    private String name;
    private int age;
    private String color;

    public Cat(String name, int age, String color){
        this(name, age);
        this.color = color;
    }

    public Cat(String name, int age){
        this.name = name;
        this.age = age;
    }
    public Cat(String name){
        this.name = name;
        this.age = 0;
    }

    public void meow() {
        System.out.println(name + ": meow. . . ");

    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return this.age = age;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }


    @Override
    public String toString() {
        return "cat.Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", color='" + color + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cat cat = (Cat) o;
        return age == cat.age && Objects.equals(name, cat.name) && Objects.equals(color, cat.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, color);
    }
}