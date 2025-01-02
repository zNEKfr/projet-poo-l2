package entities;

import java.util.HashMap;
import java.util.Map;
import main.Recuperable;

public class Market {
    private Map<String, Integer> RecuperablePrices; // Prix des ressources
    private Map<String, Integer> machinePrices;  // Prix des machines
    Player player;


    public Market(Player player) {
        RecuperablePrices = new HashMap<>();
        machinePrices = new HashMap<>();
        initializePrices();
        
        this.player=player;

    }

    // Initialiser les prix des ressources et des machines
   // Ajoute une liste pour les variantes de machines
private void initializePrices() {
    RecuperablePrices.put("Iron", 10);
    RecuperablePrices.put("Wood", 5);
    RecuperablePrices.put("Coal", 8);
    RecuperablePrices.put("Fiber", 12);

    machinePrices.put("Harvester", 100);
    machinePrices.put("Factory", 150);

    // Ajoute les variantes
    machinePrices.put("Harvester XL", 200);  // Harvester avec grande capacité
    machinePrices.put("Harvester Rapide", 250); // Harvester rapide
    machinePrices.put("Factory Fragile", 120);  // Factory moins chère mais fragile
    machinePrices.put("Factory Polyvalente", 300); // Factory configurable
}
public boolean buyMachine(String machineName, Player player) {
    int price = getMachinePrice(machineName);
    if (player.getMoney() < price) {
        System.out.println("Pas assez d'argent pour acheter : " + machineName);
        return false;
    }

    // Déduire l'argent
    player.addMoney(-price);

    // Créer et ajouter la machine ou la récolteuse
    if (machineName.contains("Harvester")) {
        Harvester harvester = new Harvester(machineName);
        player.getInventoryObject().addHarvester(harvester); 
    } else {
        Machine machine = new Machine(machineName);
        player.getInventoryObject().addMachine(machine);
    }

    System.out.println("Achat réussi : " + machineName);
    return true;
}

    // Obtenir le prix d'une ressource
    public int getResourcePrice(Recuperable resource) {
        return resource.getPrix();
    }

    // Obtenir le prix d'une machine
    public int getMachinePrice(String machineName) {
        return machinePrices.getOrDefault(machineName, 0);
    }

    public Map<String, Integer> getResourcePrices() {
        return RecuperablePrices;
    }

    public Map<String, Integer> getMachinePrices() {
        return machinePrices;
    }
    // Méthode pour vendre une ressource
public int sellResource(Recuperable resource, int quantity, int availableQuantity) {
    if (quantity <= 0 || quantity > availableQuantity) {
        return 0; // Transaction invalide
    }
    int pricePerUnit = getResourcePrice(resource);
    return pricePerUnit * quantity; // Montant gagné
}

// Méthode pour acheter une machine
public boolean buyMachine(String machineName, int playerMoney) {
    int price = getMachinePrice(machineName);
    return playerMoney >= price; // Retourne true si le joueur a assez d'argent
}



}

