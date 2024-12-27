package resources;

public class Coal extends Resource {
    public Coal(int quantity, int maxQuantity) {
        super("Coal", quantity, maxQuantity,50000);
    }

    

    public Coal(int quantity){
        super("Coal", quantity);
    } 


    public Coal createCopy(){
        return new Coal(this.getQuantity());
    }
}
