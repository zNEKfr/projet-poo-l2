package entities;

import java.awt.Image;
import main.Armes.Recette;
import main.Recuperable;
import main.utils.ImageLoader;

public class Factory extends Machine {
    private Recette currentRecipe; // Recette actuellement configurée
    private boolean isCrafting; // Indique si le crafting est en cours
    private final Inventory factoryInventory; // Inventaire interne de la Factory
     private Image convoyer = ImageLoader.getImage("conveyor");

    public Factory(String name,int quantity,Player player) {
        super(name,quantity,player);
        this.factoryInventory = new Inventory(); // Utilisation de la classe Inventory
        this.isCrafting = false;
    }

    public Image getImage(){
        return convoyer;
    } 

    public Factory createCopy(){
        return new Factory("Factory" ,super.getQuantity(),super.getPlayer());
    }

    // Ajouter une ressource à l'inventaire de la Factory
    public void FromPlayerInventoryToInventory(Recuperable resource) {
        Recuperable NewRes = resource.createCopy();
        if (player.enleverInventory(resource)) {
            factoryInventory.addInventory(NewRes);
        } else {
            System.out.println("Impossible : quantité insuffisante chez le joueur.");
        }
    }

    // Transférer une ressource de l'inventaire de la Factory vers celui du joueur
    public void FromInventoryToPlayerInventory(Recuperable resource) {
        Recuperable NewRes = resource.createCopy();
        if (factoryInventory.enleverInventory(resource)) {
            this.player.addInventory(NewRes);
        } else {
            System.out.println("Impossible : quantité insuffisante dans la Factory.");
        }
    }

    // Obtenir les ressources dans l'inventaire de la Factory
    public Recuperable[] getInventory() {
        return factoryInventory.getInventory();
    }

    // Configurer une recette pour la Factory
    @Override
    public void configure(Recette recipe) {
        if (isCrafting) {
            System.out.println("La Factory est déjà en cours de crafting !");
            return;
        }
        this.currentRecipe = recipe;
        System.out.println("Recette configurée : " + recipe.getResultName());
    }

    // Lancer le crafting continu
    public void startCrafting() {
        if (isCrafting || currentRecipe == null) {
            System.out.println("Impossible de lancer le crafting !");
            return;
        }

        isCrafting = true;
        new Thread(() -> {
            while (isCrafting) {
                try {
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

    // Vérifier si la recette peut être craftée (sans consommer les ressources)
    private boolean canCraft() {
        for (String ingredient : currentRecipe.getIngredients().keySet()) {
            int requiredQuantity = currentRecipe.getIngredients().get(ingredient);
            if (!hasSufficientResource(ingredient, requiredQuantity)) {
                return false; // Au moins un ingrédient est insuffisant
            }
        }
        return true; // Tous les ingrédients sont suffisants
    }

    // Vérifier la disponibilité d'une ressource sans la consommer
    private boolean hasSufficientResource(String resourceName, int quantity) {
        for (Recuperable item : factoryInventory.getInventory()) {
            if (item.getName().equals(resourceName) && item.getQuantity() >= quantity) {
                return true;
            }
        }
        return false;
    }

    // Consommer les ressources nécessaires pour la recette
    private void consumeIngredients() {
        for (String ingredient : currentRecipe.getIngredients().keySet()) {
            int requiredQuantity = currentRecipe.getIngredients().get(ingredient);
            removeFromInventory(ingredient, requiredQuantity);
        }
    }

    // Effectuer un crafting unique
    private void craftOnce() throws InterruptedException {
        System.out.println("Crafting de " + currentRecipe.getResultName() + " démarré.");
        Thread.sleep(currentRecipe.getCraftingTime());
        factoryInventory.addInventory(currentRecipe.getResult().createCopy());
        System.out.println("Crafting terminé : " + currentRecipe.getResultName() + " ajouté à l'inventaire de la Factory.");
    }

    // Arrêter le crafting
    public void stopCrafting() {
        isCrafting = false;
    }

    // Retirer une ressource de l'inventaire de la Factory
    public boolean removeFromInventory(String resourceName, int quantity) {
        for (Recuperable item : factoryInventory.getInventory()) {
            if (item.getName().equals(resourceName) && item.getQuantity() >= quantity) {
                item.setQuantity(item.getQuantity() - quantity);
                return true;
            }
        }
        return false; // Ressource non disponible ou quantité insuffisante
    }

    public boolean isCrafting() {
        return isCrafting;
    }

    public Inventory getFactoryInventory() {
        return factoryInventory;
    }
}
