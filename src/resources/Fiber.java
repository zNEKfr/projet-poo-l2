package resources;

public class Fiber extends Resource {
    public Fiber(int quantity, int maxQuantity) {
        super("Fiber", quantity, maxQuantity,10000);
    }

    //@Override
    /*public void regenerate() {
        // Régénération spécifique aux fibres végétales (plus rapide)
        if (getQuantity() < getMaxQuantity()) {
            super.harvest(-3); // Ajoute 3 au stock
            System.out.println("Les fibres végétales ont été régénérées.");
        }
    }*/
}

