package classes;

public abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("--- Détails du Véhicule ---");
        System.out.println("Marque: " + brand);
        System.out.println("Modèle: " + model);
        System.out.println("Année: " + year);
        System.out.println("Type de Carburant: " + getFuelType());
    }

    public abstract String getFuelType();
}