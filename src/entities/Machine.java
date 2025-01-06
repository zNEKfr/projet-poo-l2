package entities;

import main.Armes.Recette;
import main.Recuperable;

public abstract class Machine extends Recuperable{
    private int posX;
    private int posY;
    private Inventory inventaire;
    protected Player player; // Protégé pour les sous-classes

    public Machine(String name,int quantity,Player player) {
       super(name,quantity);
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

    public void setPosX(int posX) {
         this.posX=posX;
    }

    public void setPosY(int posY) {
        this.posY=posY;
    }



    public String getName() {
        return super.getName();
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
