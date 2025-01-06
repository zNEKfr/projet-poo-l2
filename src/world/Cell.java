

package world;

import java.awt.*;
import java.awt.image.BufferedImage;
import main.utils.ImageLoader;

public class Cell {
    private CellType type;
    private Object content; // Contient une ressource, une machine, ou autre élément

    public Cell(CellType type) {
        this.type = type;
    }

    public CellType getType() {
        return type;
    }

   

    public Object getContent() {
        return content;
    }
    public void setType(CellType type) {
        this.type = type;
    }

    public void setContent(Object content) {
        this.content = content;
    }

    public Image getImage() {
        Image baseImage = ImageLoader.getImage("grasst"); // Fond vert (grasst)

        // Superpose une image spécifique en fonction du type de cellule
        switch (type) {
            case EMPTY:
                return ImageLoader.getImage("sablet");
            case PLAYER:
                return ImageLoader.getImage("player");
            case MARKET:
                return ImageLoader.getImage("market");
            case RESOURCE:
                return ImageLoader.getImage("grasst");
            case IRON:
                return combineImages(baseImage, ImageLoader.getImage("iron"));
            case WOOD:
                return combineImages(baseImage, ImageLoader.getImage("wood"));
            case COAL:
                return combineImages(baseImage, ImageLoader.getImage("coal"));
            case FIBER:
                return combineImages(baseImage, ImageLoader.getImage("fiber"));
            case MACHINE:
                return combineImages(baseImage, ImageLoader.getImage("conveyor"));
            case HARVESTER:
                return combineImages(baseImage, ImageLoader.getImage("harvester"));
            default:
                return null;
        }
    }

    private Image combineImages(Image base, Image overlay) {
        int width = Math.max(base.getWidth(null), overlay.getWidth(null));
        int height = Math.max(base.getHeight(null), overlay.getHeight(null));

        BufferedImage combined = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();

        // Dessine la base
        g.drawImage(base, 0, 0, null);

        // Dessine l'élément par-dessus
        g.drawImage(overlay, 0, 0, null);
        g.dispose();

        return combined;
    }

    public boolean hasHarvester() {
        return type == CellType.HARVESTER;
    }

    public boolean hasMachine() {
        return type == CellType.MACHINE;
    }
}
