
package entities;

import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import main.Recuperable;
import resources.GenericResource;
import resources.Resource;
import world.Cell;
import world.CellType;
import world.Map;

public class Harvester {
    private String targetResourceType;

    int size;
    private String name;
    private int capacity = 50; // Capacité maximale
    private int currentStorage = 0; // Stock actuel
    private Map gameMap;
    private List<GenericResource> inventory = new ArrayList<>();


    public Harvester(String name) {
        this.name = name;
        this.capacity=50;
        this.currentStorage = 0;
        this.gameMap = gameMap;
    }
    public Harvester(String name, int capacity) {
        this.name = name;
        this.capacity = 50;
        this.currentStorage = 0;
        this.gameMap = gameMap;
    }
     public int getCapacity() {
        return capacity;
    }
    public String getTargetResourceType() {
        return targetResourceType;
    }

    public int getCurrentStorage() {
        return currentStorage;
    }
    public void setTargetResourceType(String targetResourceType) {
        this.targetResourceType = targetResourceType;
    }

    
    public void startHarvesting(Map gameMap, int x, int y) {
        new Thread(() -> {
            while (currentStorage < capacity) {
                try {
                    // Trouver la cellule adjacente contenant la ressource cible
                    Resource targetResource = findAdjacentResource(gameMap, x, y);
                    if (targetResource != null && targetResource.getName().equals(targetResourceType)) {
                        int collected = targetResource.collect(1); // Récolte 1 unité
                        currentStorage += collected;
    
                        System.out.println("Récolté 1 unité de " + targetResourceType + 
                                           ". Stock actuel : " + currentStorage + "/" + capacity);
                    } else {
                        System.out.println("Ressource adjacente épuisée ou incorrecte.");
                    }
                    Thread.sleep(5000); // 5 secondes
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        }).start();
    }
        
    
    /**
     * Récolte une quantité de ressource et la stocke.
     * @param resource La ressource à récolter.
     */
    public void harvest(Resource resource) {
        if (currentStorage >= capacity) {
            System.out.println("Stock de la récolteuse plein !");
            return;
        }
    
        int spaceLeft = capacity - currentStorage;
        int collected = resource.collect(spaceLeft);
    
        if (collected > 0) {
            currentStorage += collected;
            System.out.println("Récolté " + collected + " unités de " + resource.getName() +
                               ". Stock actuel : " + currentStorage + "/" + capacity);
    
            inventory.add(new GenericResource(resource.getName(), collected));
        }
    
        // Log supplémentaire pour vérifier la cellule après récolte
        System.out.println("[harvest] Après récolte, contenu dans la cellule : " +
                           resource.getName() + " avec quantité : " + resource.getQuantity());
    }
    
    
    
    
    
    

    public Harvester() {
        
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Harvester{name='" + name + "'}";
    }

    public void harvestAdjacentResources(Map gameMap, int x, int y) {
        Resource adjacentResource = findAdjacentResource(gameMap, x, y);
    
        if (adjacentResource != null) {
            System.out.println("[harvestAdjacentResources] Ressource trouvée : " + adjacentResource.getName() +
                               " avec quantité : " + adjacentResource.getQuantity());
    
            int amountToHarvest = Math.min(adjacentResource.getQuantity(), capacity - currentStorage);
            System.out.println("[harvestAdjacentResources] Quantité à récolter : " + amountToHarvest);
    
            if (amountToHarvest > 0) {
                adjacentResource.setQuantity(adjacentResource.getQuantity() - amountToHarvest);
                currentStorage += amountToHarvest;
    
                System.out.println("[harvestAdjacentResources] Récolté " + amountToHarvest + " unités de " +
                                   adjacentResource.getName() + ". Stock actuel : " + currentStorage + "/" + capacity);
    
                // Mettre à jour la cellule pour refléter la nouvelle quantité
                System.out.println("[harvestAdjacentResources] Ressource " + adjacentResource.getName() +
                                   " mise à jour à " + adjacentResource.getQuantity() + " sur la carte.");
            } else {
                System.out.println("[harvestAdjacentResources] Ressource " + adjacentResource.getName() +
                                   " adjacente épuisée mais surveillée pour régénération.");
            }
        } else {
            System.out.println("[harvestAdjacentResources] Aucune ressource valide adjacente détectée !");
        }
    }
    
    
    private Resource findAdjacentResource(Map gameMap, int x, int y) {
        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},  // Haut, Bas, Gauche, Droite
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1} // Diagonales
        };
    
        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];
    
            if (gameMap.isWithinBounds(nx, ny)) {
                Cell adjacentCell = gameMap.getCell(nx, ny);
    
                if (adjacentCell != null && adjacentCell.getContent() instanceof Resource resource) {
                    // Log pour identifier la cellule vérifiée
                    System.out.println("[findAdjacentResource] Type de cellule : " + adjacentCell.getType() +
                                       " | Quantité : " + resource.getQuantity());
    
                    if (resource.getQuantity() > 0) {
                        // Ressource valide
                        return resource;
                    } else {
                        // Ressource épuisée mais toujours valide
                        System.out.println("[findAdjacentResource] Ressource adjacente épuisée mais pourrait se régénérer.");
                        return resource; // On retourne aussi la ressource épuisée pour permettre la surveillance
                    }
                }
            }
        }
        System.out.println("[findAdjacentResource] Aucune ressource adjacente détectée !");
        return null;
    }
    
    
    

public int transferToPlayer(Player player) {
    if (inventory.isEmpty()) {
        System.out.println("Aucune ressource à transférer !");
        return 0;
    }

    for (GenericResource res : inventory) {
        player.addInventory(res);
        System.out.println(res.getQuantity() + " unités de " + res.getName() + " transférées dans l'inventaire du joueur.");
    }

    int totalTransferred = currentStorage;
    inventory.clear(); // Vider le stockage après le transfert
    currentStorage = 0;

    return totalTransferred;
}

    
    
    
}
