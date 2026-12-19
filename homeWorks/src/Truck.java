import java.sql.SQLOutput;

public class Truck extends Vehicle{

    private double maxLoadTons;
    private double currentLoadTons;
    private int axleCount;
    private boolean hasTrailer;


    public Truck(String model, int year, int maxSpeed, String fuelType, double maxLoadTons, int axleCount) {
        super(model, year, maxSpeed, fuelType);
        this.axleCount = axleCount;
        this.maxLoadTons = maxLoadTons;
        this.currentLoadTons = 0.0;
        this.hasTrailer = false;
    }

    public void loadCargo (double weight) {
        if (weight < 0) {
            System.out.println(model + ": вес груза должен быть больше нуля!");
            return;
        }
        if (currentLoadTons + weight > maxLoadTons) {
            System.out.println(model + ": перегруз!");
        } else {
            currentLoadTons =+ weight;
            System.out.println(model + ": загружено - " + weight + " т. Текущий груз: " + currentLoadTons + " т.");
        }
    }

    public void unloadCargo () {
        currentLoadTons = 0.0;
        System.out.println(model + ": кузов полностью разгружен!");
    }

    public void attachTrailer () {
        hasTrailer = true;
        System.out.println(model + ": прицеп подцеплен!");
    }

    public void detachTrailer () {
        hasTrailer = false;
        System.out.println(model + ": прицеп отцеплен!");
    }

    @Override
    public void info () {
        super.info();
        System.out.println("        [Грузовик] Грузоподъемность: " + maxLoadTons + " т. | Осей: " + axleCount + " | Текущий груз: " + currentLoadTons + " т. | Прицеп: " + (hasTrailer ? "Да" : "Нет"));
    }
}
