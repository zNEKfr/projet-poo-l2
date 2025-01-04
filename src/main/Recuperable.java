package main;

import java.awt.Image;

public abstract class Recuperable {
    private int quantity;
    private String name;
    private int prix;

    public Recuperable(String name, int quantity, int prix) {
        this.name = name;
        this.quantity = quantity;
        this.prix = prix;
    }

    public Recuperable(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() { // Fournit un getter concret pour accéder au nom
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract Image getImage();

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

        public abstract Recuperable createCopy();

}
