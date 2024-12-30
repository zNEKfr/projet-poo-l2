package main.Armes;
import main.*;

public  abstract class  Arme extends Recuperable{

    private int degat;

    public Arme(String nom,int quantity,int prix,int degat){
        super(nom,quantity,prix);
        this.degat=degat;
    }


    public int getDegat() {
        return degat;
    }

    public void setDegat(int degat) {
        this.degat = degat;
    }

    


   
    
}
