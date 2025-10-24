package classes;

import interfaces.Drivable;

public class Motorcycle extends Vehicle implements Drivable {
    public Motorcycle(String brand, String model, int year) {
    super(brand, model, year);
}

    @Override
    public String getFuelType() {
        return "Essence";
    }

    @Override
    public void start() {
        System.out.println(brand + " " + model + " (Moto) démarre avec un rugissement. Brrr!");
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " " + model + " (Moto) accélère rapidement, sensation de vent.");
    }

    @Override
    public void brake() {
        System.out.println(brand + " " + model + " (Moto) utilise les freins avant et arrière.");
    }
}
