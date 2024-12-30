package main.Armes;


public class Arme {
    private final String nom;
    private final int degats;
    private final Recette recette; // La recette pour fabriquer cette arme

    // Constructeur
    public Arme(String nom, int degats, Recette recette) {
        this.nom = nom;
        this.degats = degats;
        this.recette = recette;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public int getDegats() {
        return degats;
    }

    public Recette getRecette() {
        return recette;
    }

}
