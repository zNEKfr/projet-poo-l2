package world;

import java.awt.*;
import java.awt.image.BufferedImage;
import main.utils.ImageLoader;

public class Cell {
    private CellType type;      // Type de la cellule
    private Object content;     // Contenu de la cellule (e.g., Factory, Harvester, Resource)

    /**
     * Constructeur de la cellule.
     * @param type Le type de la cellule.
     */
    public Cell(CellType type) {
        this.type = type;
        this.content = null; // Initialement, pas de contenu
    }

    /**
     * Récupère le type de la cellule.
     * @return Le type de la cellule.
     */
    public CellType getType() {
        return type;
    }

    /**
     * Modifie le type de la cellule.
     * @param type Le nouveau type de la cellule.
     */
    public void setType(CellType type) {
        this.type = type;
        this.content = null; // Réinitialise le contenu lorsqu'on change le type
    }

    /**
     * Récupère le contenu de la cellule.
     * @return Le contenu de la cellule, ou null si elle est vide.
     */
    public Object getContent() {
        return content;
    }

    /**
     * Définit le contenu de la cellule.
     * Vérifie que le contenu est cohérent avec le type de la cellule.
     * @param content Le contenu à associer à la cellule.
     */
    public void setContent(Object content) {
        if ((type == CellType.FACTORY && !(content instanceof entities.Factory)) ||
            (type == CellType.HARVESTER && !(content instanceof entities.Harvester)) ||
            (type.isResource() && !(content instanceof resources.Resource))) {
            throw new IllegalArgumentException("Contenu incompatible avec le type de cellule : " + type);
        }
        this.content = content;
    }

    /**
     * Retourne l'image associée à la cellule.
     * @return L'image correspondant au type et au contenu de la cellule.
     */
    public Image getImage() {
        Image baseImage = ImageLoader.getImage("grasst"); // Fond vert par défaut

        switch (type) {
            case EMPTY:
                return ImageLoader.getImage("sablet");
            case PLAYER:
                return ImageLoader.getImage("Player");
            case MARKET:
                return ImageLoader.getImage("market");
            case RESOURCE:
                return ImageLoader.getImage("grasst");
            case IRON:
                return ImageLoader.getImage("iron");
            case WOOD:
                return ImageLoader.getImage("wood");
            case COAL:
                return ImageLoader.getImage("coal");
            case FIBER:
                return ImageLoader.getImage("fiber");
            case FACTORY:
                return ImageLoader.getImage("conveyor");
            case HARVESTER:
                return ImageLoader.getImage("harvester");
            default:
                return baseImage; // Par défaut, retourne le fond de base
        }
    }

    /**
     * Combine deux images : un fond et une superposition.
     * @param base L'image de fond.
     * @param overlay L'image à superposer.
     * @return L'image combinée.
     */
    private Image combineImages(Image base, Image overlay) {
        int width = Math.max(base.getWidth(null), overlay.getWidth(null));
        int height = Math.max(base.getHeight(null), overlay.getHeight(null));

        BufferedImage combined = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();

        g.drawImage(base, 0, 0, null);
        g.drawImage(overlay, 0, 0, null);
        g.dispose();

        return combined;
    }
}
