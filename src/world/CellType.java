package world;
import entities.*;
import resources.*;

public enum CellType {
    EMPTY,       // Case vide
    PLAYER,      // Point de départ
    MARKET,      // Marché
    RESOURCE,    // Ressource générique
    MACHINE,     // Machine (récolteuse, usine, etc.)
    IRON,        // Fer
    WOOD,        // Bois
    COAL,        // Charbon
    FIBER;       // Fibres végétales

    private Object content;

    /**
     * Initialise le contenu d'une cellule avec des valeurs x (disponible) et y (max).
     * @param x La valeur disponible
     * @param y La valeur maximale
     */
    public void create(int x, int y) {
        switch (this) {
            case IRON -> this.content = new Iron(x, y);
            case FIBER -> this.content = new Fiber(x, y);
            case WOOD -> this.content = new Wood(x, y);
            case COAL -> this.content = new Coal(x, y);
            case MACHINE -> this.content = new Machine();
            default -> throw new UnsupportedOperationException("Ce type de cellule ne prend pas de paramètres x, y.");
        }
    }

    /**
     * Initialise le contenu d'une cellule de type PLAYER avec un nom.
     * @param name Le nom du joueur
     */
    public void create(String name) {
        if (this == PLAYER) {
            this.content = new Player(name);
        } else {
            throw new UnsupportedOperationException("Cette méthode est réservée au type PLAYER.");
        }
    }

    /**
     * Retourne le contenu de la cellule.
     * @return Le contenu de la cellule
     */
    public Object getContent() {
        if (this.content == null) {
            throw new IllegalStateException("Le contenu n'a pas été initialisé. Appelez create() d'abord.");
        }
        return this.content;
    }

    public boolean isResource() {
        return this == WOOD || this == COAL || this == IRON || this == FIBER;
    }

    
}