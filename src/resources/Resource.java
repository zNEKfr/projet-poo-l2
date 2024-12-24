package resources;

public abstract class Resource {
    private String name;       // Nom de la ressource
    private int quantity;      // Quantité disponible
    private int maxQuantity;   // Quantité maximale (capacité totale)
    

    public Resource(String name, int quantity, int maxQuantity) {
        this.name = name;
        this.quantity = quantity;
        this.maxQuantity = maxQuantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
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

    public void regenerate() {
        if (quantity < maxQuantity) {
            quantity++; // Régénération progressive
            System.out.println(name + " régénéré. Nouvelle quantité : " + quantity);
        }
    }
}

