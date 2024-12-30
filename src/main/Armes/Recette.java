package main.Armes;

import java.util.HashMap;
import java.util.Map;

public class Recette {
    private final String resultName; // Nom du résultat
    private Arme result; // Objet résultant du craft
    private final Map<String, Integer> ingredients; // Ingrédients nécessaires

    public Recette(String resultName, Arme result) {
        this.resultName = resultName;
        this.result = result;
        this.ingredients = new HashMap<>();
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

    // Si nécessaire, méthode pour modifier le résultat après la création
    public void setResult(Arme result) {
        this.result = result;
    }
}
