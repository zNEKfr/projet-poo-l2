package entities;

import java.awt.Image;
import java.util.EnumSet;
import main.Armes.Recette;
import main.Recuperable;
import main.utils.ImageLoader;

public class Factory extends Machine {
    private Recette currentRecipe; 
    private boolean isCrafting; 
    private final Inventory factoryInventory; 
    private final EnumSet<MachineFeature> features; 
    private int baseCapacity = 100; 
    private double craftingSpeedMultiplier = 1.0; 
    private Image convoyer = ImageLoader.getImage("conveyor");
    private final FactoryPanel panel;

    public Factory(String name, int quantity, Player player, MachineFeature... features) {
        super(name, quantity, player);
        this.factoryInventory = new Inventory(); // Utilisation de la classe Inventory
        this.isCrafting = false;
        this.features = EnumSet.noneOf(MachineFeature.class);
        for (MachineFeature feature : features) {
            this.features.add(feature);
            applyFeature(feature); // Appliquer les modifications correspondantes
        }
    
        // Appliquer la capacité maximale une fois les fonctionnalités ajoutées
        factoryInventory.setQuantityMax(baseCapacity);
    
        this.panel = new FactoryPanel(this, getPlayer());
    }
    

    public FactoryPanel GetPanel() {
        return new FactoryPanel(this, getPlayer());
    }
    
    


    public void UpdateInventory(){
        panel.updateInventory();
    }

    public Image getImage() {
        return convoyer;
    }

    public Factory createCopy() {
        // Créer une nouvelle Factory avec les mêmes caractéristiques de base
        Factory temp = new Factory(super.getName(), super.getQuantity(), super.getPlayer(), features.toArray(new MachineFeature[0]));
        
        // Copier les positions
        temp.setPosX(getPosX());
        temp.setPosY(getPosY());
        
        // Copier l'inventaire
        
        
        // Copier les états internes
        temp.currentRecipe = this.currentRecipe; // Copier la recette actuelle si nécessaire
        temp.isCrafting = this.isCrafting; // Copier l'état de crafting
        temp.baseCapacity = this.baseCapacity; // Capacité de base
        temp.craftingSpeedMultiplier = this.craftingSpeedMultiplier; // Multiplicateur de vitesse
    
        return temp;
    }
    

    private void applyFeature(MachineFeature feature) {
        switch (feature) {
            case RAPIDE -> craftingSpeedMultiplier = 0.5; // Réduit le temps de crafting de moitié
            case XL -> baseCapacity = 50; // Capacité maximale augmentée
            case POLYVALENTE -> System.out.println("Machine polyvalente : reconfiguration permise.");
            case FRAGILE -> baseCapacity = 20; // Capacité maximale réduite pour les machines fragiles
        }
    
        // Ajuster la capacité maximale de l'inventaire après application de la fonctionnalité
        factoryInventory.setQuantityMax(baseCapacity);
    }
    

    // Méthodes pour gérer l'inventaire
    public void FromPlayerInventoryToInventory(Recuperable resource) {
        Recuperable newRes = resource.createCopy();
        if (player.enleverInventory(resource)) {
            factoryInventory.addInventory(newRes);
        } 
    }

    public void FromInventoryToPlayerInventory(Recuperable resource) {
        Recuperable newRes = resource.createCopy();
        if (factoryInventory.enleverInventory(resource)) {
            this.player.addInventory(newRes);
        } 
    }

    public Recuperable[] getInventory() {
        return factoryInventory.getInventory();
    }

    public boolean removeFromInventory(String resourceName, int quantity) {
        for (Recuperable item : factoryInventory.getInventory()) {
            if (item.getName().equals(resourceName) && item.getQuantity() >= quantity) {
                item.setQuantity(item.getQuantity() - quantity);
                return true;
            }
        }
        return false;
    }

    // Gestion des recettes
    @Override
    public void configure(Recette recipe) {
        if (isCrafting && !features.contains(MachineFeature.POLYVALENTE)) {
            System.out.println("La Factory n'est pas polyvalente et est déjà en cours de crafting !");
            return;
        }
        this.currentRecipe = recipe;
        System.out.println("Recette configurée : " + recipe.getResultName());
    }

    public void startCrafting() {
        if (isCrafting || currentRecipe == null) {
            System.out.println("Impossible de lancer le crafting !");
            return;
        }

        isCrafting = true;
        new Thread(() -> {
            while (isCrafting) {
                try {
                    if (features.contains(MachineFeature.FRAGILE) && Math.random() < 0.1) {
                        System.out.println("La machine fragile a cessé de fonctionner, redémarrage requis !");
                        stopCrafting();
                        return;
                    }

                    if (canCraft()) {
                        consumeIngredients();
                        craftOnce();
                    } else {
                        System.out.println("Ingrédients insuffisants pour continuer le crafting.");
                        stopCrafting();
                    }
                } catch (InterruptedException e) {
                    System.out.println("Crafting interrompu !");
                }
            }
        }).start();
    }

    private boolean canCraft() {
        for (String ingredient : currentRecipe.getIngredients().keySet()) {
            int requiredQuantity = currentRecipe.getIngredients().get(ingredient);
            if (!hasSufficientResource(ingredient, requiredQuantity)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasSufficientResource(String resourceName, int quantity) {
        for (Recuperable item : factoryInventory.getInventory()) {
            if (item.getName().equals(resourceName) && item.getQuantity() >= quantity) {
                return true;
            }
        }
        return false;
    }

    private void consumeIngredients() {
        for (String ingredient : currentRecipe.getIngredients().keySet()) {
            int requiredQuantity = currentRecipe.getIngredients().get(ingredient);
            removeFromInventory(ingredient, requiredQuantity);
        }
    }

    private void craftOnce() throws InterruptedException {
        System.out.println("Crafting de " + currentRecipe.getResultName() + " démarré.");
        Thread.sleep((long) (currentRecipe.getCraftingTime() * craftingSpeedMultiplier));
        factoryInventory.addInventory(currentRecipe.getResult().createCopy());
        System.out.println("Crafting terminé : " + currentRecipe.getResultName() + " ajouté à l'inventaire de la Factory.");
    }

    public void stopCrafting() {
        isCrafting = false;
    }

    public boolean isCrafting() {
        return isCrafting;
    }

    public Inventory getFactoryInventory() {
        return factoryInventory;
    }

    public boolean hasFeature(MachineFeature feature) {
        return features.contains(feature);
    }

  

    
}

