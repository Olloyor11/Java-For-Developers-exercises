package classes_exercises.v1;

public class CarDealership {
    private String name;
    private int capacityOfGarage;
    private Car [] allCarsInStock;

    public CarDealership(String name, int capacityOfGarage) {
        this.name = name;
        this.capacityOfGarage = capacityOfGarage;
        this.allCarsInStock = new Car[capacityOfGarage];
    }

    public String getName() {
        return name;
    }

    public int getCapacityOfGarage() {
        return capacityOfGarage;
    }

    public Car[] getAllCarsInStock() {
        return allCarsInStock;
    }

    public void addCar(Car car){
        int currentStockSize = countNumberOfCars();

        if (currentStockSize < capacityOfGarage){
            allCarsInStock[currentStockSize] = car;
            System.out.println(car.getManufacturer() + " " + car.getEngineType() + "added to the" + name + "Garage");
        }else {
            System.out.println("Sorry you can not add a car");
        }
    }

    public int countNumberOfCars(){
        int count = 0;
        for (Car car : allCarsInStock){
            if (car != null)
                count++;

        }
        return count;
    }

    public Car findCarByManufacturer(String manufacturer){
        for (Car car : allCarsInStock){
            if(car.getManufacturer().equalsIgnoreCase(manufacturer)){
                return car;
            }
        }
        return null;
    }
}
