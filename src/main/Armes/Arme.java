package main.Armes;

import java.awt.Image;
import main.Recuperable;
import main.utils.ImageLoader;

public class Arme extends Recuperable {
    private final int degats;
    private Recette recette;

    public Arme(String nom, int degats, int quantity, Recette recette) {
        super(nom, quantity);
        this.degats = degats;
        this.recette = recette;
    }

    public int getDegats() {
        return degats;
    }

    public Recette getRecette() {
        return recette;
    }

    public void setRecette(Recette recette) {
        this.recette = recette;
    }

    public Arme createCopy() {
        return new Arme(super.getName(), this.degats, this.getQuantity(), recette);
    }

     public Image getImage(){
        if(super.getName()=="Arc")
        return ImageLoader.getImage("bow");
        if(super.getName()=="Bouclier")
        return ImageLoader.getImage("defence");
        if(super.getName()=="Pioche")
        return ImageLoader.getImage("Pickaxe");
        if(super.getName()=="Épée")
        return ImageLoader.getImage("sword");
        else {return null;}
    }
}
