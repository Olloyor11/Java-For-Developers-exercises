package garage;

import car.Carsexercise;

import java.util.Arrays;
import java.util.Objects;

public class Garage {
    private int number;
    private int capacity;
    private Carsexercise[] cars;

    public Garage(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
        this.cars = new Carsexercise[capacity];
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Carsexercise[] getCars() {
        return cars;
    }

    public void setCars(Carsexercise[] cars) {
        this.cars = cars;
    }

    @Override
    public String toString() {
        return "Garage{" +
                "number=" + number +
                ", capacity=" + capacity +
                ", cars=" + Arrays.toString(cars) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Garage garage = (Garage) o;
        return number == garage.number && capacity == garage.capacity && Objects.deepEquals(cars, garage.cars);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, capacity, Arrays.hashCode(cars));
    }
}
