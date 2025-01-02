package entities;

import main.Armes.Recette;
import main.Recuperable;

public abstract class Machine {
    private int posX;
    private int posY;
    private String name;
    private Inventory inventaire;
    protected Player player; // Protégé pour les sous-classes

    public Machine( Player player) {
       
        this.inventaire = new Inventory();
        this.player = player;
    }

    // Encapsulation
    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public String getName() {
        return name;
    }

    public Inventory getInventaire() {
        return inventaire;
    }

    public Player getPlayer() {
        return player;
    }

    // Méthode générique pour récupérer une copie de l'inventaire
    public Recuperable[] getInventoryCopy() {
        return inventaire.getInventory();
    }

    // Méthodes abstraites pour des comportements spécifiques
    
    public abstract void configure(Recette recette); // Configuration de la machine
}
