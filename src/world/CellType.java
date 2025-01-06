package world;

public enum CellType {
    EMPTY,       // Case vide
    PLAYER,      // Point de départ
    FACTORY,     // Usine
    HARVESTER,   // Récolteuse
    MARKET,      // Marché
    RESOURCE,    // Ressource générique
    IRON,        // Fer
    WOOD,        // Bois
    COAL,        // Charbon
    FIBER;       // Fibres végétales

    /**
     * Vérifie si le type de cellule correspond à une ressource.
     * @return true si la cellule est une ressource, sinon false.
     */
    public boolean isResource() {
        return this == WOOD || this == COAL || this == IRON || this == FIBER;
    }
}
