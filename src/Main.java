public class Main {
    public static void main(String[] args) {

        CarRentalSystem system = new CarRentalSystem();

        system.addCar(new Car("C1","Toyota","Camry",3000));
        system.addCar(new Car("C2","Honda","City",2500));
        system.addCar(new Car("C3","Hyundai","Creta",3500));
        system.addCar(new Car("C4","Mahindra","Scorpio",4000));
        system.addCar(new Car("C5","Tata","Nexon",2800));
        system.addCar(new Car("C6","Kia","Seltos",3600));
        system.addCar(new Car("C7","Maruti","Swift",2000));
        system.addCar(new Car("C8","Maruti","Baleno",2200));
        system.addCar(new Car("C9","Skoda","Slavia",3200));
        system.addCar(new Car("C10","Volkswagen","Virtus",3400));
        system.addCar(new Car("C11","Toyota","Fortuner",5000));
        system.addCar(new Car("C12","MG","Hector",4200));


        system.menu();
    }
}