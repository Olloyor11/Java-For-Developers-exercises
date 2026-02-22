package garage;

import car.Carsexercise;

public class GarageService {

    public boolean addCarToGarage(Carsexercise carsexercise, Garage garage){

        if(carsexercise == null){
            throw new IllegalArgumentException("Car can not be null");
        }
        int count = 0;
        for (Carsexercise c : garage.getCars()) {
            if (c != null){
                count++;
            }
        }
        if (count >= garage.getCapacity()){
            //add car to garage
            return false;
        }
        return true;
    }

}
