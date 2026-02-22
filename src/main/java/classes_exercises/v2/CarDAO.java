package classes_exercises.v2;

public class CarDAO {
    static final Car[] cars;

    static {
        cars = new Car[]{
                new Car("Toyota",
                        "Camry",
                        "2020",
                        "Petrol",
                        "ABC 123"),

                new Car("Honda",
                        "Civic",
                        "2019",
                        "Petrol",
                        "XYZ 456"),

                new Car("Ford",
                        "Mustang",
                        "2021",
                        "Petrol",
                        "MST 789"),

                new Car("Chevrolet",
                        "Corvette", "2022",
                        "Petrol",
                        "CVT 321"),

                new Car("BMW",
                        "M3",
                        "2021",
                        "Petrol",
                        "BMW 001"),

                new Car("Mercedes",
                        "C300",
                        "2020",
                        "Diesel",
                        "MRC 202"),

                new Car("Audi",
                        "A4",
                        "2019",
                        "Diesel",
                        "AUD 404"),

                new Car("Nissan",
                        "GT-R",
                        "2020",
                        "Petrol",
                        "GTR 777"),

                new Car("Porsche",
                        "911",
                        "2022",
                        "Petrol",
                        "POR 911"),

                new Car("Lamborghini",
                        "Huracan",
                        "2021",
                        "Petrol",
                        "LMB 010"),


        };
    }
}
