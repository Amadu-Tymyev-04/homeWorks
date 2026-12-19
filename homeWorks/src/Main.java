public class Main {
    public static void main(String[] args) {
        Car sedan = new Car("Toyota Carina", 1993, 240, "Бензин", 4, "Седан", 5, true);
        Truck cyberTruck = new Truck("Mercedes", 2010, 180, "Дизель", 30.0, 3);

        // Работа с классом наследником Car
        sedan.info();
        sedan.startEngine();
        sedan.toggleClimateControl();
        sedan.stop();
        sedan.openTrunk();

        // Работа с классом наследником Truck
        cyberTruck.info();
        cyberTruck.attachTrailer();
        cyberTruck.loadCargo(10.0);
        cyberTruck.loadCargo(25.0); // Перегруз
        cyberTruck.startEngine();
        cyberTruck.stop();
        cyberTruck.unloadCargo();

    }
}