

package resources;

import java.awt.Image;
import main.*;

import java.awt.Image;
import main.Recuperable;

public abstract class Resource extends Recuperable{
    private int maxQuantity;   // Quantité maximale (capacité totale)
    private int timeRegeneration;
    private boolean regenerating = false;
    private boolean takeResource=false; 

    public Resource(String name, int quantity, int maxQuantity) {
        super(name, quantity);
        this.maxQuantity = maxQuantity;
    }
    

    public void setMaxQuantity(int maxQuantity) {
        this.maxQuantity = maxQuantity;
    }


    /**
     * Récolte une quantité spécifique de la ressource.
     * @param amount La quantité à récolter.
     * @return La quantité réellement récoltée.
     */
    
    

   
    

    public  Resource(String name, int quantity, int maxQuantity,int timeReg) {
        super(name,quantity);
        this.maxQuantity = maxQuantity;
        this.timeRegeneration=timeReg;
    }

    public Resource(String name, int quantity){
        super(name,quantity);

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


   
    

    public void setInventory(int  qtt){
        
    }

    public abstract Resource createCopy();

    public abstract Image getImage();

    public synchronized int collect(int amount) {
        if (amount <= 0) {
            return 0;
        }
        int collected = Math.min(getQuantity(), amount);
        setQuantity(getQuantity() - collected);
        System.out.println("Collecté : " + collected + ", restant : " + getQuantity());
        return collected;
    }
    
    
    public synchronized void regenerate() {
        if (getQuantity() < maxQuantity && !regenerating) {
            regenerating = true;
            new Thread(() -> {
                while (getQuantity() < maxQuantity) {
                    try {
                        Thread.sleep(timeRegeneration);
                        synchronized (this) {
                            setQuantity(getQuantity() + 1);
                            System.out.println("[regenerate] " + getName() + " régénérée à " + getQuantity());
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                regenerating = false;
            }).start();
        }
    }
    
    
    
    

    
}