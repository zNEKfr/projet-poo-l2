package resources;

import java.awt.Image;
import main.utils.ImageLoader;

public class Coal extends Resource {
        private Image coal = ImageLoader.getImage("coal");

    public Coal(int quantity, int maxQuantity) {
        super("Coal", quantity, maxQuantity,50000);
    }

    

    public Coal(int quantity){
        super("Coal", quantity,30);
    } 


    public Coal createCopy(){
        return new Coal(this.getQuantity());
    }

    public Image getImage(){
        return coal;
    }

    
}
