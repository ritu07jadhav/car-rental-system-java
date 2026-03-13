public class Car {
    private String carId;
    private String brand;
    private String model;
    private double basePrice;
    boolean isAvailable;

    public Car(String carId, String brand, String model, double basePrice){
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.isAvailable = true;
    }

    public String getCarId(){
        return carId;
    }

    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public double calculateCarPrice(int rentDays){
        return basePrice * rentDays;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void rentCar(){
        this.isAvailable = false;
    }

    public void returnCar(){
        this.isAvailable = true;
    }
}
