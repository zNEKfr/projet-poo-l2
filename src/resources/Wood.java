package resources;

import java.awt.Image;
import main.utils.ImageLoader;

public class Wood extends Resource {
    int quantity;
    int maxQuantity;
    private boolean regenerating = false; 
    int timeRegeneration;

    public Wood(int quantity, int maxQuantity) {
        super("Wood", quantity, maxQuantity,10000);
        this.quantity=quantity;
        this.maxQuantity=maxQuantity;
        timeRegeneration=2000;
    }

    public Wood(int quantity){
        super("Wood", quantity,5);
    }

    public Wood createCopy(){
        return new Wood(this.getQuantity());
    }

    public Image getImage(){
        return ImageLoader.getImage("wood");
    }

    

    

    
}

