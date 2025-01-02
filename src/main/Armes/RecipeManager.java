package main.Armes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecipeManager {

    private static final Map<String, Recette> recipes = new HashMap<>();

    static {
        // Recette pour une épée
        Recette swordRecipe = new Recette("Épée", new Arme("Épée", 15, 1,1,150, null));
        swordRecipe.addIngredient("Iron", 5);
        swordRecipe.addIngredient("Wood", 2);
        swordRecipe.setCraftingTime(15000); // Temps de crafting : 5 secondes
        swordRecipe.getResult().setRecette(swordRecipe);
        recipes.put("Sword", swordRecipe);
    
        // Recette pour un arc
        Recette bowRecipe = new Recette("Arc", new Arme("Arc", 10, 1,1, 80,null));
        bowRecipe.addIngredient("Wood", 3);
        bowRecipe.addIngredient("Fiber", 4);
        bowRecipe.setCraftingTime(8000); // Temps de crafting : 3 secondes
        bowRecipe.getResult().setRecette(bowRecipe);
        recipes.put("Bow", bowRecipe);
    
        // Recette pour une pioche
        Recette pickaxeRecipe = new Recette("Pioche", new Arme("Pioche", 8, 1,1,100, null));
        pickaxeRecipe.addIngredient("Iron", 3);
        pickaxeRecipe.addIngredient("Wood", 2);
        pickaxeRecipe.addIngredient("Coal", 1);
        pickaxeRecipe.setCraftingTime(30000); // Temps de crafting : 7 secondes
        pickaxeRecipe.getResult().setRecette(pickaxeRecipe);
        recipes.put("Pickaxe", pickaxeRecipe);
    
        // Recette pour un bouclier
        Recette shieldRecipe = new Recette("Bouclier", new Arme("Bouclier", 20, 1,1,250, null));
        shieldRecipe.addIngredient("Wood", 5);
        shieldRecipe.addIngredient("Iron", 2);
        shieldRecipe.setCraftingTime(60000); // Temps de crafting : 6 secondes
        shieldRecipe.getResult().setRecette(shieldRecipe);
        recipes.put("Shield", shieldRecipe);
    }
    

    // Récupérer une recette par son nom
    public static Recette getRecipe(String recipeName) {
        if (!recipes.containsKey(recipeName)) {
            throw new IllegalArgumentException("Recette inconnue : " + recipeName);
        }
        return recipes.get(recipeName);
    }

    // Récupérer toutes les recettes disponibles
    public static List<Recette> getAllRecipes() {
        return new ArrayList<>(recipes.values());
    }
}
