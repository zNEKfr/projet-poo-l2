package entities;
import java.util.ArrayList;
import main.Armes.Recette;
import main.Recuperable;

public class Inventory{

    private  ArrayList<Recuperable> resource;
    
    
    
    

    public Inventory(){
        resource=new ArrayList<>();
    }
    

    public  void addInventory(Recuperable resource){
        boolean find=false;
        for(Recuperable res : this.resource){
            if(res.getName().equals(resource.getName())){
                res.setQuantity(res.getQuantity()+resource.getQuantity());
                System.out.println(res.getQuantity());
                find=true;
                break; 
            }
        }
        if(!find){
            this.resource.add(resource.createCopy());    
        }
    }

    public Recuperable[] getInventory(){
       
        Recuperable temp[]=new Recuperable[resource.size()];
        for (int i = 0; i < resource.size(); i++) {
            temp[i] = resource.get(i); 
        }
        return temp;
    }

   

   public class Craft {

        // Vérifier si une recette peut être réalisée
        public boolean canCraft(Recette recette) {
            for (String ingredientName : recette.getIngredients().keySet()) {
                int requiredQuantity = recette.getIngredients().get(ingredientName);

                boolean found = false;
                for (Recuperable item : resource) {
                    if (item.getName().equals(ingredientName) && item.getQuantity() >= requiredQuantity) {
                        found = true;
                        System.out.println("can craft");
                        break;
                    }
                }

                if (!found) {
                    return false; // Pas assez de cet ingrédient
                }
            }
            return true; // Toutes les ressources nécessaires sont disponibles
        }

        // Réaliser le craft en consommant les ressources
        // Réaliser le craft en consommant les ressources
public boolean craft(Recette recette) {
    if (!canCraft(recette)) {
        return false; // Impossible de crafter
    }

    // Consommer les ressources nécessaires
    for (String ingredientName : recette.getIngredients().keySet()) {
        int requiredQuantity = recette.getIngredients().get(ingredientName);

        for (Recuperable item : resource) {
            if (item.getName().equals(ingredientName)) {
                item.setQuantity(item.getQuantity() - requiredQuantity);
                break;
            }
        }
    }

    // Ajouter le résultat du craft à l'inventaire
    Recuperable craftedItem = recette.getResult();
    addInventory(craftedItem);

    System.out.println("Craft réussi ! Vous avez créé : " + craftedItem.getName());
    return true; // Craft réussi
}

    }
}

    
