package resources;

public class Wood extends Resource {
    public Wood(int quantity, int maxQuantity) {
        super("Wood", quantity, maxQuantity);
    }

    @Override
    public void regenerate() {
        // Régénération spécifique au bois (par exemple, plus rapide)
        if (getQuantity() < getMaxQuantity()) {
            super.harvest(-2); // Ajoute 2 au stock
            System.out.println("Le bois a été régénéré.");
        }
    }
}

