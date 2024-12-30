package main.Armes;

import java.util.HashMap;
import java.util.Map;

public class Recette {
    private final String resultName; // Nom du résultat (ex : "Épée", "Arc", etc.)
    private final Map<String, Integer> ingredients; // Ingrédients nécessaires

    public Recette(String resultName) {
        this.resultName = resultName;
        this.ingredients = new HashMap<>();
    }

    public void addIngredient(String ingredientName, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }
        ingredients.put(ingredientName, quantity);
    }

    public String getResultName() {
        return resultName;
    }

    public Map<String, Integer> getIngredients() {
        return new HashMap<>(ingredients);
    }
}
