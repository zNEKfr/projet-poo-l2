package main.Armes;

import java.util.HashMap;
import java.util.Map;

public class Recette {
    private final String resultName; // Nom du résultat
    private final Arme result; // Objet résultant du craft
    private final Map<String, Integer> ingredients; // Ingrédients nécessaires

    private long craftingTime; // Temps nécessaire pour le crafting (en millisecondes)
    private boolean isCrafting; // Indique si la recette est en cours de crafting
    private long craftingStartTime; // Moment où le crafting a commencé

    public Recette(String resultName, Arme result) {
        this.resultName = resultName;
        this.result = result;
        this.ingredients = new HashMap<>();
        this.craftingTime = 0; // Par défaut, pas de délai
        this.isCrafting = false;
    }

    public void addIngredient(String ingredientName, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }
        ingredients.put(ingredientName, quantity);
    }

    public Map<String, Integer> getIngredients() {
        return new HashMap<>(ingredients);
    }

    public String getResultName() {
        return resultName;
    }

    public Arme getResult() {
        return result;
    }

    public long getCraftingTime() {
        return craftingTime;
    }

    public void setCraftingTime(long craftingTime) {
        if (craftingTime < 0) {
            throw new IllegalArgumentException("Le temps de crafting doit être positif.");
        }
        this.craftingTime = craftingTime;
    }

    public boolean isCrafting() {
        if (isCrafting) {
            long elapsed = System.currentTimeMillis() - craftingStartTime;
            if (elapsed >= craftingTime) {
                isCrafting = false; // Le crafting est terminé
            }
        }
        return isCrafting;
    }

    public void startCrafting() {
        if (!isCrafting) {
            this.isCrafting = true;
            this.craftingStartTime = System.currentTimeMillis();
        } else {
            throw new IllegalStateException("Le crafting est déjà en cours !");
        }
    }
}
