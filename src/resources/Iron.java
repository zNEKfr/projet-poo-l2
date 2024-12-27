package resources;

public class Iron extends Resource {
    public Iron(int quantity, int maxQuantity) {
        super("Iron", quantity, maxQuantity,30000);
    }

    public Iron(int quantity) {
        super("Iron", quantity);
    }


    public Iron createCopy(){
        return new Iron(this.getQuantity());
    }

    
}
