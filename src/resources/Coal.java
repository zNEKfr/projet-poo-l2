package resources;

public class Coal extends Resource {
    public Coal(int quantity, int maxQuantity) {
        super("Coal", quantity, maxQuantity,50000);
    }

    /*@Override
    public void regenerate() {
        // Régénération spécifique au charbon (par exemple, modérée)
        if (getQuantity() < getMaxQuantity()) {
            super.harvest(-1); // Ajoute 1 au stock
            System.out.println("Le charbon a été régénéré.");
        }
    }*/
}
