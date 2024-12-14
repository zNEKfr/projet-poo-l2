package world;

import main.utils.ImageLoader;
import resources.Resource;
import java.awt.image.BufferedImage;
import java.awt.*;

public class Cell {
    private CellType type;
    private Resource resource;

    public Cell(CellType type) {
        this.type = type;
    }

    public CellType getType() {
        return type;
    }

    public void setType(CellType type) {
        this.type = type;
    }

    public Image getImage() {
 Image baseImage = ImageLoader.getImage("grasst"); // Fond vert (grasst)

    // Superpose une ressource si elle existe
    
        
        switch (type) {
            case EMPTY:
                return ImageLoader.getImage("sablet"); // Image de sable
            case START:
                return ImageLoader.getImage("start"); // Image du point de départ
            case MARKET:
                return ImageLoader.getImage("market"); // Image du marché
            case RESOURCE:
                return ImageLoader.getImage("grasst"); // Image générique pour une ressource
            case IRON:
                return ImageLoader.getImage("iron"); // Image spécifique pour le fer
            case WOOD:
                return ImageLoader.getImage("wood"); // Image spécifique pour le bois
            case COAL:
                return ImageLoader.getImage("coal"); // Image spécifique pour le charbon
            case FIBER:
                return ImageLoader.getImage("fiber"); // Image spécifique pour les fibres
            case MACHINE:
                return ImageLoader.getImage("conveyor"); // Image pour une machine
            default:
                return null; // Aucun type correspondant
        }
    }

    private Image combineImages(Image base, Image overlay) {
        int width = Math.max(base.getWidth(null), overlay.getWidth(null));
        int height = Math.max(base.getHeight(null), overlay.getHeight(null));
    
        BufferedImage combined = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();
    
        // Dessine la base (grasst)
        g.drawImage(base, 0, 0, null);
    
        // Dessine l'image de la ressource par-dessus
        g.drawImage(overlay, 0, 0, null);
        g.dispose();
    
        return combined;
    }
    
    
     public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public boolean hasResource() {
        return resource != null && !resource.isDepleted();
    }
}

