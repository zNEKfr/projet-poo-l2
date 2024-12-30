package main.Armes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeManager {

    private static final Map<String, Recette> recipes = new HashMap<>();

    // Initialisation des recettes
    static {
        // Recette pour une épée
        Recette swordRecipe = new Recette("swordRecipe");
        swordRecipe.addIngredient("Iron", 5);
        swordRecipe.addIngredient("Wood", 2);
        recipes.put("Sword", swordRecipe);

        // Recette pour un arc
        Recette bowRecipe = new Recette("bowRecipe");
        bowRecipe.addIngredient("Wood", 3);
        bowRecipe.addIngredient("Fiber", 4);
        recipes.put("Bow", bowRecipe);

        // Recette pour une pioche
        Recette pickaxeRecipe = new Recette("pickaxeRecipe");
        pickaxeRecipe.addIngredient("Iron", 3);
        pickaxeRecipe.addIngredient("Wood", 2);
        pickaxeRecipe.addIngredient("Coal", 1);
        recipes.put("Pickaxe", pickaxeRecipe);

        // Recette pour un bouclier
        Recette shieldRecipe = new Recette("shieldRecipe");
        shieldRecipe.addIngredient("Wood", 5);
        shieldRecipe.addIngredient("Iron", 2);
        recipes.put("Shield", shieldRecipe);
    }

    // Récupérer une recette par son nom
    public static Recette getRecipe(String recipeName) {
        if (!recipes.containsKey(recipeName)) {
            throw new IllegalArgumentException("Recette inconnue : " + recipeName);
        }
        return recipes.get(recipeName);
    }

    public static List<Recette> getAllRecipes() {
    return new ArrayList<>(recipes.values());
    }
}
