package main.utils;

import java.util.HashMap;

public class Inventory {
    private HashMap<String, Integer> resources;

    public Inventory() {
        this.resources = new HashMap<>();
    }

    public void addResource(String name, int amount) {
        resources.put(name, resources.getOrDefault(name, 0) + amount);
    }

    public int getResourceCount(String name) {
        return resources.getOrDefault(name, 0);
    }

    public void printInventory() {
        System.out.println("Inventaire :");
        for (String name : resources.keySet()) {
            System.out.println("- " + name + ": " + resources.get(name));
        }
    }
}
