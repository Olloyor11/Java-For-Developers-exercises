package car;

public class CarDAO {
    private static Carsexercise[] cars;
    private static int nextAvailableSlot = 0;

    public static final int CAPACITY = 100;

    static {
        cars = new Carsexercise[CAPACITY];
    }

    public void saveCar(Carsexercise car){
        if (nextAvailableSlot + 1 >= 100){
            //grow db
        }

        cars[nextAvailableSlot] = car;
        ++nextAvailableSlot;
    }

}
