import classes.Car;
import classes.Motorcycle;
import classes.Truck;
import classes.Vehicle;
import interfaces.Drivable;
import interfaces.Serviceable;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Créer une liste de Vehicle
        List<Vehicle> vehicleFleet = new ArrayList<>();

        // Ajouter un objet de chaque type (y compris un vieux camion!)
        vehicleFleet.add(new Car("Toyota", "Corolla", 2022));
        vehicleFleet.add(new Motorcycle("Harley-Davidson", "Iron 883", 2024));
        // Ce camion a 6 ans (2025 - 2019 = 6), il aura donc besoin d'entretien.
        vehicleFleet.add(new Truck("Volvo", "FH16", 2019));
        vehicleFleet.add(new Car("BMW", "X5", 2018));


        System.out.println("==========================================");
        System.out.println("         Système de Gestion des Véhicules         ");
        System.out.println("==========================================");

        // Boucler sur la liste et appeler les méthodes communes
        for (Vehicle v : vehicleFleet) {

            // Méthode concrète de Vehicle
            v.displayInfo();

            // Les véhicules sont aussi Drivable, on peut appeler ces méthodes
            // On doit caster ou s'assurer que l'objet est Drivable, 
            // ce qui est le cas ici par la conception.
            if (v instanceof Drivable) {
                Drivable d = (Drivable) v;
                d.start();
                d.accelerate();
                d.brake();
            }

            // Vérifier si le véhicule est Serviceable (Seul le Truck l'est)
            if (v instanceof Serviceable) {
                Serviceable s = (Serviceable) v;
                System.out.println("Vérification du service...");
                if (s.needsService()) {
                    System.out.println("🚨 Service requis!");
                    s.performService();
                } else {
                    System.out.println("✅ Pas de service requis pour l'instant.");
                }
            }

            System.out.println("\n------------------------------------------\n");
        }
    }
}