package entities;

import java.util.ArrayList;
import main.Armes.Recette;
import main.Armes.RecipeManager;
import main.Recuperable;

public class Inventory {

    private ArrayList<Recuperable> resource;
    private Thread inventoryUpdaterThread; // Thread pour la mise à jour
    private volatile boolean running; // Contrôle pour arrêter le thread si nécessaire

    public Inventory() {
        resource = new ArrayList<>();
        startInventoryUpdater(); // Lancer le thread au démarrage
    }

    public void addInventory(Recuperable resource) {
        boolean find = false;
        for (Recuperable res : this.resource) {
            if (res.getName().equals(resource.getName())) {
                res.setQuantity(res.getQuantity() + resource.getQuantity());
                System.out.println(res.getQuantity());
                find = true;
                break;
            }
        }
        if (!find) {
            this.resource.add(resource.createCopy());
        }
    }

    public Recuperable[] getInventory() {
        Recuperable temp[] = new Recuperable[resource.size()];
        for (int i = 0; i < resource.size(); i++) {
            temp[i] = resource.get(i);
        }
        return temp;
    }

    public void startInventoryUpdater() {
        running = true; // Indiquer que le thread doit tourner
        inventoryUpdaterThread = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(2000); // Pause de 2 secondes
                    updateInventoryAndCraft(); // Mettre à jour l'inventaire et les crafts
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        inventoryUpdaterThread.setDaemon(true); // Thread en arrière-plan
        inventoryUpdaterThread.start();
    }

    public void stopInventoryUpdater() {
        running = false; // Arrêter le thread proprement
        if (inventoryUpdaterThread != null) {
            inventoryUpdaterThread.interrupt();
        }
    }

    private void updateInventoryAndCraft() {
        System.out.println("Mise à jour de l'inventaire...");
        for (Recuperable res : resource) {
            System.out.println(res.getName() + ": " + res.getQuantity());
        }

        System.out.println("Mise à jour des crafts disponibles...");
        updateCrafts(); // Mettre à jour les crafts disponibles
    }

    private void updateCrafts() {
        for (Recette recette : RecipeManager.getAllRecipes()) {
            if (new Craft().canCraft(recette)) {
                System.out.println("Craft possible : " + recette.getResultName());
            } else {
                System.out.println("Craft non disponible : " + recette.getResultName());
            }
        }
    }

    public class Craft {

        public boolean canCraft(Recette recette) {
            for (String ingredientName : recette.getIngredients().keySet()) {
                int requiredQuantity = recette.getIngredients().get(ingredientName);

                boolean found = false;
                for (Recuperable item : resource) {
                    if (item.getName().equals(ingredientName) && item.getQuantity() >= requiredQuantity) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    return false; // Pas assez de cet ingrédient
                }
            }
            return true; // Toutes les ressources nécessaires sont disponibles
        }

        public boolean craft(Recette recette) {
            if (recette.isCrafting()) {
                System.out.println("Le crafting de cette recette est déjà en cours. Veuillez patienter.");
                return false; // Crafting en cours
            }

            if (!canCraft(recette)) {
                return false; // Pas assez de ressources
            }

            for (String ingredientName : recette.getIngredients().keySet()) {
                int requiredQuantity = recette.getIngredients().get(ingredientName);

                for (Recuperable item : resource) {
                    if (item.getName().equals(ingredientName)) {
                        item.setQuantity(item.getQuantity() - requiredQuantity);
                        break;
                    }
                }
            }

            recette.startCrafting();
            System.out.println("Craft lancé : " + recette.getResultName() + ". Temps estimé : " + recette.getCraftingTime() + " ms");

            new Thread(() -> {
                try {
                    Thread.sleep(recette.getCraftingTime());
                    addInventory(recette.getResult().createCopy());
                    System.out.println("Craft terminé : " + recette.getResultName());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

            return true; // Craft lancé avec succès
        }
    }
}
