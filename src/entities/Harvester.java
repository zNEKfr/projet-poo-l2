package entities;

public class Harvester {
    int size;
    private String name;

    public Harvester(String name) {
        this.name = name;
    }

    public Harvester() {
        
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Harvester{name='" + name + "'}";
    }
}
