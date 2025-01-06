package resources;

import java.awt.Image;
import main.*;

public abstract class Resource extends Recuperable{
    private int maxQuantity;   // Quantité maximale (capacité totale)
    private int timeRegeneration;
    private boolean regenerating = false;
    private boolean takeResource=false; 
    

    public  Resource(String name, int quantity, int maxQuantity,int timeReg) {
        super(name,quantity);
        this.maxQuantity = maxQuantity;
        this.timeRegeneration=timeReg;
    }

    public Resource(String name, int quantity,int prix){
        super(name,quantity,prix);

    }
    public boolean getTakeResource(){
        return takeResource;
    }
    public void setTakeResource(boolean a){
         takeResource=a;
    }


    public int getMaxQuantity() {
        return maxQuantity;
    }

    public void harvest(int amount) {
        if (amount > 0 && getQuantity()>= amount) {
            setQuantity(getQuantity()-amount); 
            System.out.println(amount + " " + getName() + " récoltés. Reste : " + getQuantity());
        } else {
            System.out.println("Quantité insuffisante pour récolter !");
        }
    }

    public boolean isDepleted() {
        return getQuantity() <= 0;
    }

    

    public void giveRessource(){
        if(!isDepleted()){
            takeResource=true;
            System.out.println("   voici la quantité"+this.getQuantity());
            
            this.setQuantity(0);
            
        }
        else{
            System.out.println("La quantité n'est pas encore disponible"+" 0");
        }
    }


    public void regenerate() {
        if (getQuantity() < maxQuantity && !regenerating) { // Si la ressource n'a pas atteint la limite et qu'elle n'est pas en régénération
            regenerating = true; // Indique que la régénération a commencé
            new Thread(() -> { // Utilisation d'un thread pour régénérer la ressource en arrière-plan
                while (getQuantity() < maxQuantity) {
                    try {
                        setQuantity(getQuantity()+1);
                        Thread.sleep(timeRegeneration); // Délai entre chaque régénération (1 seconde)
    
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                regenerating = false; // Une fois la quantité maximale atteinte, on arrête la régénération
            }).start();
        }
    }

    public void setInventory(int  qtt){
        
    }

    public abstract Resource createCopy();

    public abstract Image getImage();


   

    
}