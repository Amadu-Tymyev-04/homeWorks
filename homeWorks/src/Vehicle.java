import java.sql.SQLOutput;

public class Vehicle {
    protected String model;
    protected int year;
    protected int maxSpeed;
    protected int currentSpeed;
    protected String fuelType;
    protected boolean isEngineRunning;

    public Vehicle (String model, int year, int maxSpeed, String fuelType) {
        this.model = model;
        this.year = year;
        this.maxSpeed = maxSpeed;
        this.currentSpeed = currentSpeed;
        this.fuelType = fuelType;
        this.isEngineRunning = isEngineRunning;
    }

    public void info () {
        System.out.println("Марка: " + model + " Год выпуска: " + year + " Максимальная скорость: " + maxSpeed + " км/ч" + " Топливо: " + fuelType);
    }

    public void startEngine () {
        if (!isEngineRunning) {
            isEngineRunning = true;
            System.out.println(model + ": двигатель запущен!");
        } else {
            System.out.println(model + ": двигатель уже работает!");
        }
    }

    public void stopEngine () {
        if (currentSpeed > 0) {
            System.out.println(model + ": нельзя заглушить двигатель на ходу!");
            return;
        }
        isEngineRunning = false;
        System.out.println(model + ": двигатель заглушен");
    }

    public void stop () {
        currentSpeed = 0;
        System.out.println(model + ": полная остановка!");
    }
}
