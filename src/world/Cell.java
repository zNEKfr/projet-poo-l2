package world;

import main.utils.ImageLoader;

import java.awt.*;

public class Cell {
    private CellType type;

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
        switch (type) {
            case EMPTY:
                return ImageLoader.getImage("sablet");
            case START:
                return ImageLoader.getImage("start");
            case MARKET:
                return ImageLoader.getImage("market");
            case RESOURCE:
                return ImageLoader.getImage("grasst");
            case MACHINE:
                return ImageLoader.getImage("conveyor");
            default:
                return null;
        }
    }
}

