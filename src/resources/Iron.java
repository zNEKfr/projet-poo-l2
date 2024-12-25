package resources;

public class Iron extends Resource {
    public Iron(int quantity, int maxQuantity) {
        super("Iron", quantity, maxQuantity,30000);
    }

    /*@Override
    public void regenerate() {
        // Régénération spécifique au fer (par exemple, plus lente)
        if (getQuantity() < getMaxQuantity()) {
            super.harvest(-1); // Ajoute 1 au stock
            System.out.println("Le minerai de fer a été régénéré.");
        }
    }*/
}
