package classes_exercises.v1;

import java.util.Objects;

public class Car {
    private String manufacturer;
    private EngineType engineType;
    private double price;

    public Car(String manufacturer, EngineType engineType, double price){
        this.manufacturer = manufacturer;
        this.engineType = engineType;
        this.price = price;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public EngineType getEngineType() {
        return engineType;
    }

    public void setEngineType(EngineType engineType) {
        this.engineType = engineType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(manufacturer, car.manufacturer) && Objects.equals(engineType, car.engineType) && Objects.equals(price, car.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(manufacturer, engineType, price);
    }

    @Override
    public String toString() {
        return "Car{" +
                "manufacturer='" + manufacturer + '\'' +
                ", engineType='" + engineType + '\'' +
                ", price=" + price +
                '}';
    }
}
