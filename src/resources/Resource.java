package resources;

public abstract class Resource {
    public String name;       // Nom de la ressource
    private int quantity;      // Quantité disponible
    private int maxQuantity;   // Quantité maximale (capacité totale)
    private int timeRegeneration;
    private boolean regenerating = false;
    private boolean takeResource=false; 
    

    public  Resource(String name, int quantity, int maxQuantity,int timeReg) {
        this.name = name;
        this.quantity = quantity;
        this.maxQuantity = maxQuantity;
        this.timeRegeneration=timeReg;
    }

    public Resource(String name, int quantity){
        this.name=name;
        this.quantity=quantity;

    }
    public boolean getTakeResource(){
        return takeResource;
    }
    public void setTakeResource(boolean a){
         takeResource=a;
    }
    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int qtt){
        this.quantity=qtt;
    }

    public int getMaxQuantity() {
        return maxQuantity;
    }

    public void harvest(int amount) {
        if (amount > 0 && quantity >= amount) {
            quantity -= amount;
            System.out.println(amount + " " + name + " récoltés. Reste : " + quantity);
        } else {
            System.out.println("Quantité insuffisante pour récolter !");
        }
    }

    public boolean isDepleted() {
        return quantity <= 0;
    }

    

    public void giveRessource(){
        if(!isDepleted()){
            takeResource=true;
            System.out.println("   voici la quantité"+this.quantity);
            
            this.quantity=0;
            
        }
        else{
            System.out.println("La quantité n'est pas encore disponible"+" 0");
        }
    }


    public void regenerate() {
        if (quantity < maxQuantity && !regenerating) { // Si la ressource n'a pas atteint la limite et qu'elle n'est pas en régénération
            regenerating = true; // Indique que la régénération a commencé
            new Thread(() -> { // Utilisation d'un thread pour régénérer la ressource en arrière-plan
                while (quantity < maxQuantity) {
                    try {
                        quantity++; // Augmenter la quantité
                        System.out.println(name + " régénéré. Nouvelle quantité : " + quantity);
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


   

    
}

