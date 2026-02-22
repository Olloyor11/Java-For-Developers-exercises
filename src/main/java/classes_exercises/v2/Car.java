package classes_exercises.v2;

public class Car {
    private String manufacturer;
    private String model;
    private String yearOfProduction;
    private String fuelType;
    private String licencePlateNumber;

    public Car(String manufacturer, String yearOfProduction, String model, String fuelType, String licencePlateNumber) {
        this.manufacturer = manufacturer;
        this.yearOfProduction = yearOfProduction;
        this.model = model;
        this.fuelType = fuelType;
        this.licencePlateNumber = licencePlateNumber;
    }



    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getYearOfProduction() {
        return yearOfProduction;
    }

    public void setYearOfProduction(String yearOfProduction) {
        this.yearOfProduction = yearOfProduction;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getLicencePlateNumber() {
        return licencePlateNumber;
    }

    public void setLicencePlateNumber(String licencePlateNumber) {
        this.licencePlateNumber = licencePlateNumber;
    }

    @Override
    public String toString() {
        return "Car{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", yearOfProduction='" + yearOfProduction + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", licencePlateNumber='" + licencePlateNumber + '\'' +
                '}';
    }
}
