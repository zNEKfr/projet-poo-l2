package resources;

import java.awt.Image;
import main.utils.ImageLoader;

public class Iron extends Resource {
    public Iron(int quantity, int maxQuantity) {
        super("Iron", quantity,maxQuantity, 30000);
    }

    public Iron(int quantity) {
        super("Iron", quantity,10);
    }

    public Iron createCopy() {
        return new Iron(this.getQuantity());
    }

    public Image getImage() {
        return ImageLoader.getImage("iron");
    }
}
