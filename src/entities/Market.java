package entities;

import java.util.HashMap;
import java.util.Map;

public class Market {
    private Map<String, Integer> resourcePrices; // Prix des ressources
    private Map<String, Integer> machinePrices;  // Prix des machines

    public Market() {
        resourcePrices = new HashMap<>();
        machinePrices = new HashMap<>();
        initializePrices();
    }

    // Initialiser les prix des ressources et des machines
   // Ajoute une liste pour les variantes de machines
private void initializePrices() {
    resourcePrices.put("Iron", 10);
    resourcePrices.put("Wood", 5);
    resourcePrices.put("Coal", 8);
    resourcePrices.put("Fiber", 12);

    machinePrices.put("Harvester", 100);
    machinePrices.put("Factory", 150);

    // Ajoute les variantes
    machinePrices.put("Harvester XL", 200);  // Harvester avec grande capacité
    machinePrices.put("Harvester Rapide", 250); // Harvester rapide
    machinePrices.put("Factory Fragile", 120);  // Factory moins chère mais fragile
    machinePrices.put("Factory Polyvalente", 300); // Factory configurable
}


    // Obtenir le prix d'une ressource
    public int getResourcePrice(String resourceName) {
        return resourcePrices.getOrDefault(resourceName, 0);
    }

    // Obtenir le prix d'une machine
    public int getMachinePrice(String machineName) {
        return machinePrices.getOrDefault(machineName, 0);
    }

    public Map<String, Integer> getResourcePrices() {
        return resourcePrices;
    }

    public Map<String, Integer> getMachinePrices() {
        return machinePrices;
    }
    // Méthode pour vendre une ressource
public int sellResource(String resourceName, int quantity, int availableQuantity) {
    if (quantity <= 0 || quantity > availableQuantity) {
        return 0; // Transaction invalide
    }
    int pricePerUnit = getResourcePrice(resourceName);
    return pricePerUnit * quantity; // Montant gagné
}

// Méthode pour acheter une machine
public boolean buyMachine(String machineName, int playerMoney) {
    int price = getMachinePrice(machineName);
    return playerMoney >= price; // Retourne true si le joueur a assez d'argent
}

}

