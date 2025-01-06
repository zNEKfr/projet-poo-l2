package entities;

import java.util.HashMap;
import java.util.Map;
import main.Recuperable;

public class Market {
    private Map<String, Integer> machinePrices; // Prix des machines
    private Player player;

    public Market(Player player) {
        this.player = player;
        this.machinePrices = new HashMap<>();
        initializePrices();
    }

    // Initialiser les prix des machines
    private void initializePrices() {
        // Prix des machines de base et variantes
        machinePrices.put("Harvester", 100);
        machinePrices.put("Factory", 150);
        machinePrices.put("Harvester XL", 200); 
        machinePrices.put("Harvester Rapide", 250); 
        machinePrices.put("Factory Fragile", 120); 
        machinePrices.put("Factory Polyvalente", 300);
    }

    // Obtenir le prix d'une ressource
    public int getResourcePrice(Recuperable resource) {
        return resource.getPrix();
    }

    // Obtenir le prix d'une machine
    public int getMachinePrice(String machineName) {
        return machinePrices.getOrDefault(machineName, 0);
    }

    public Map<String, Integer> getMachinePrices() {
        return machinePrices;
    }

    // Méthode pour vendre une ressource
    public int sellResource(Recuperable resource, int quantity) {
        if (quantity <= 0 || quantity > resource.getQuantity()) {
            throw new IllegalArgumentException("Quantité invalide.");
        }
        return getResourcePrice(resource) * quantity;
    }

    // Méthode pour vérifier l'achat d'une machine
    public boolean canBuyMachine(String machineName, int playerMoney) {
        int price = getMachinePrice(machineName);
        return playerMoney >= price;
    }

    // Méthode pour effectuer une transaction et ajouter la machine au joueur
    public void transaction(String machineName) {
        Machine factory;
        switch (machineName) {
            case "Factory Fragile" -> factory = new Factory(machineName, 1, player, MachineFeature.FRAGILE);
            case "Factory Polyvalente" -> factory = new Factory(machineName, 1, player, MachineFeature.POLYVALENTE);
            case "Harvester XL" -> factory = new Harvester(machineName, 1, player, MachineFeature.XL);
            case "Harvester Rapide" -> factory = new Harvester(machineName, 1, player, MachineFeature.RAPIDE);
            default -> factory = new Factory(machineName, 1, player);
        }
        player.addInventory(factory);
    }
}
