package resources;

import java.awt.Image;
import main.utils.ImageLoader;

public class Fiber extends Resource {
    public Fiber(int quantity, int maxQuantity) {
        super("Fiber", quantity,maxQuantity,10000);
    }

    public Fiber(int quantity){
        super("Fiber", quantity,1);
    }


    public Fiber createCopy(){
        return new Fiber(this.getQuantity());
    }

    public Image getImage(){
        return ImageLoader.getImage("fiber");
    }
}

