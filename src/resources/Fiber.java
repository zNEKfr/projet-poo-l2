package resources;

public class Fiber extends Resource {
    public Fiber(int quantity, int maxQuantity) {
        super("Fiber", quantity, maxQuantity,10000);
    }

    public Fiber(int quantity){
        super("Fiber", quantity);
    }


    public Fiber createCopy(){
        return new Fiber(this.getQuantity());
    }
}

