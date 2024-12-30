package main.Armes;
import java.awt.Image;
import main.utils.ImageLoader;

public class Arc extends Arme{

    private int quantity;
    private String name;
    private int resistance;
    private boolean actif;
    private int prix;
    
    

    
    public Arc(int quantity,Recette recette,int prix,int degat){
        super("Arc",quantity,prix,degat);
    }

    public Image getImage(){
        return  ImageLoader.getImage("iron");
    }


   
    
}
