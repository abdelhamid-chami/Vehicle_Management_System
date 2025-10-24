package classes;

import interfaces.Drivable;

public class Car extends Vehicle implements Drivable {

    public Car(String brand, String model, int year) {
        super(brand, model, year);
    }

    @Override
    public String getFuelType() {
        return "Essence ou Diesel";
    }

    @Override
    public void start() {
        System.out.println(brand + " " + model + " (Voiture) est en cours de démarrage... Vroom!");
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " " + model + " (Voiture) accélère doucement.");
    }

    @Override
    public void brake() {
        System.out.println(brand + " " + model + " (Voiture) freine pour s'arrêter.");
    }
}