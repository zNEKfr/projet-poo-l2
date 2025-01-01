package main.Armes;

import java.awt.Image;
import main.Recuperable;
import main.utils.ImageLoader;

public class Arme extends Recuperable {
    private final int degats;
    private Recette recette;
    private int level;
    private int price;

    public Arme(String nom, int degats, int quantity,int level,int price, Recette recette) {
        super(nom, quantity,price);
        this.degats = degats;
        this.recette = recette;
        this.level=1;
        this.price=price;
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
        return new Arme(super.getName(), this.degats, this.getQuantity(),this.level,this.price, recette);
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

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
