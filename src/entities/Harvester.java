package entities;

import java.awt.Image;
import java.util.EnumSet;
import main.Armes.Recette;
import main.Recuperable;
import main.utils.ImageLoader;
import world.CellType;
import world.Map;

public class Harvester extends Machine {
    private final Inventory harvesterInventory; // Inventaire de la récolteuse
    private final Player player; // Joueur associé
        private final EnumSet<MachineFeature> features; 
        private int baseCapacity = 100; 
        private double craftingSpeedMultiplier = 1.0; 
        private Image harvester = ImageLoader.getImage("recolteuse");
        HarvesterPanel panel;




    public Harvester(String name, int quantity, Player player, MachineFeature... features) {
        super(name, quantity, player);
        this.harvesterInventory = new Inventory();
        this.player = player;
        this.features = EnumSet.noneOf(MachineFeature.class);
        for (MachineFeature feature : features) {
            this.features.add(feature);
            applyFeature(feature); // Appliquer les modifications correspondantes
        }
        panel=new HarvesterPanel(this,this.player);
    }

    

    @Override
    public void configure(Recette recette) {
        System.out.println("La récolteuse ne supporte pas de recettes.");
    }

    @Override
    public Recuperable createCopy() {
        Harvester copy = new Harvester(getName(), getQuantity(), getPlayer());
        copy.setPosX(getPosX());
        copy.setPosY(getPosY());
        return copy;
    }

    /**
     * Récolte les ressources dans les cellules adjacentes sur la carte.
     */
    public void harvest(Map map) {
        int[] dx = {-1, 0, 1, -1, 1, -1, 0, 1}; // Déplacements en X pour les cellules adjacentes
        int[] dy = {-1, -1, -1, 0, 0, 1, 1, 1}; // Déplacements en Y pour les cellules adjacentes

        for (int i = 0; i < dx.length; i++) {
            int nx = getPosX() + dx[i]; // Coordonnée X de la cellule adjacente
            int ny = getPosY() + dy[i]; // Coordonnée Y de la cellule adjacente

            // Vérifie si les coordonnées sont valides
            if (nx >= 0 && ny >= 0 && nx < map.getWidth() && ny < map.getHeight()) {
                var cell = map.getCell(nx, ny);

                // Si la cellule contient une ressource
                if (cell != null && cell.getContent() != null) {
                    Recuperable resource = (Recuperable)cell.getContent();
                    harvesterInventory.addInventory(resource.createCopy()); // Ajoute une copie de la ressource à l'inventaire de la récolteuse
                    cell.setType(CellType.EMPTY); // Réinitialise la cellule
                    cell.setContent(null); // Supprime le contenu de la cellule
                }
            }
        }
    }

    /**
     * Déplace une ressource de l'inventaire de la récolteuse à celui du joueur.
     */
    public void transferToPlayer(Recuperable resource) {
        if (harvesterInventory.enleverInventory(resource)) {
            player.addInventory(resource.createCopy());
        }
    }

    /**
     * Déplace une ressource de l'inventaire du joueur à celui de la récolteuse.
     */
    public void transferFromPlayer(Recuperable resource) {
        if (player.enleverInventory(resource)) {
            harvesterInventory.addInventory(resource.createCopy());
        }
    }

    public Inventory getHarvesterInventory() {
        return harvesterInventory;
    }

    private void applyFeature(MachineFeature feature) {
        switch (feature) {
            case RAPIDE -> craftingSpeedMultiplier = 0.5; // Réduit le temps de crafting de moitié
            case XL -> baseCapacity = 50; // Capacité maximale augmentée
            case POLYVALENTE -> System.out.println("Machine polyvalente : reconfiguration permise.");
            case FRAGILE -> baseCapacity = 20; // Capacité maximale réduite pour les machines fragiles
        }
    
        // Ajuster la capacité maximale de l'inventaire après application de la fonctionnalité
        harvesterInventory.setQuantityMax(baseCapacity);
    }

    @Override
    public String toString() {
        return "Harvester{name='" + getName() + "', quantity=" + getQuantity() +
                ", position=(" + getPosX() + ", " + getPosY() + ")}";
    }

    @Override
    public Image getImage() {
       return harvester;
    }

    public HarvesterPanel getPanel() {
        return panel;
    }
}
