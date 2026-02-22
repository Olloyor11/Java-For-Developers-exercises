package classes_exercises.v2;

public class Garage {
    private Car[] listOfCars;
    private int numCars;



    public Garage(int capacity) {
        listOfCars = new Car[capacity];
        numCars = 0;
    }


    public void addCar(Car car) {
        if (numCars < listOfCars.length) {
            listOfCars[numCars] = car;
            numCars++;
        } else {
            System.out.println("All slots are busy");
        }

    }

    public void removeCar(Car carToRemove) {
        for (int i = 0; i < numCars; i++) {
            if (listOfCars[i] == carToRemove) {
                for (int j = i; j < numCars - 1; j++) {
                    listOfCars[j] = listOfCars[j + 1];
                }
                listOfCars[numCars - 1] = null;
                numCars--;
                break;

            }

        }
    }

    public Car[] getAllCars() {
        Car[] allCars = new Car[numCars];
        System.arraycopy(listOfCars, 0, allCars, 0, numCars);
        return allCars;
    }


}
