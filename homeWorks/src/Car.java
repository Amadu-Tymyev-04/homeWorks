

public class Car extends Vehicle {

    private int doors;
    private String bodyType;
    private int passengerCapacity;
    private boolean hasClimateControl;
    private boolean isClimateControlOn;

    public Car (String model, int year, int maxSpeed, String fuelType, int doors, String bodyType, int passengerCapacity, boolean hasClimateControl) {
        super(model, year, maxSpeed, fuelType);
        this.doors = doors;
        this.bodyType = bodyType;
        this.passengerCapacity = passengerCapacity;
        this.hasClimateControl = hasClimateControl;
        this.isClimateControlOn = false;
    }

    public void toggleClimateControl () {
        if (!hasClimateControl) {
            System.out.println(model + ": нет климат-контроля!");
            return;
        }
        isClimateControlOn = !isClimateControlOn;
        System.out.println(model + ": климат-контроль " + (isClimateControlOn ? "включен!" : "выключен!"));
    }

    public void openTrunk () {
        System.out.println(model + ": багажник открыт!");
    }

    @Override
    public void info () {
        super.info();
        System.out.println("        [Легковой авто] Кузов: " + bodyType + " | Дверей: " + doors + " | Мест: " + passengerCapacity + " | Климат-контроль: " + (hasClimateControl ? "Есть" : "нет"));
    }
}
