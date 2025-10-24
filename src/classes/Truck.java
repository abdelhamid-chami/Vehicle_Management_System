package classes;

import interfaces.Drivable;
import interfaces.Serviceable;

public class Truck extends Vehicle implements Drivable, Serviceable {

    public Truck(String brand, String model, int year) {
        super(brand, model, year);
    }

    @Override
    public String getFuelType() {
        return "Diesel lourd";
    }

    @Override
    public void start() {
        System.out.println(brand + " " + model + " (Camion) démarre lourdement. Grondement...");
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " " + model + " (Camion) prend son temps pour accélérer.");
    }

    @Override
    public void brake() {
        System.out.println(brand + " " + model + " (Camion) active ses gros freins pneumatiques.");
    }

    // Implémentation de Serviceable
    @Override
    public void performService() {
        System.out.println("⚙️ Le " + brand + " " + model + " (Camion) reçoit un entretien complet (changement d'huile, vérification des pneus).");
    }

    @Override
    public boolean needsService() {
        // Logique: un camion a besoin d'entretien s'il a plus de 5 ans.
        int currentYear = 2025; // Supposons l'année actuelle
        if ((currentYear - this.year) > 5) {
            return true;
        } else {
            return false;
        }
    }
}