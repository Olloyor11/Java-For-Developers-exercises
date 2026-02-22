package classes_exercises.v1;

public class Main {
    static void main() {
        CarDealership dealership = new CarDealership("Best-Cars",10);

        dealership.addCar(new Car("BMW",EngineType.PETROL,235.44));
        dealership.addCar(new Car("AUDI",EngineType.PETROL,235.44));
        dealership.addCar(new Car("MERCEDES",EngineType.PETROL,235.44));
        dealership.addCar(new Car("BMW",EngineType.PETROL,235.44));
        dealership.addCar(new Car("TOYOTA",EngineType.PETROL,235.44));
        dealership.addCar(new Car("BMW",EngineType.PETROL,235.44));


        System.out.println(dealership.countNumberOfCars());
        System.out.println(dealership.findCarByManufacturer("bmw"));
    }
}
