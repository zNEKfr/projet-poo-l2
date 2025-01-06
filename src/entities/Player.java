package entities;
import java.util.ArrayList;
import java.util.List;

import main.Recuperable;
import resources.*;


public class Player {
    private int level;
    private final String name;
    private int xp;
    private int xpMax;
    private Inventory inventaire;
    private double life;
    private double maxlife;
    private double maxeat;
    private double eat;
    private int argent;
    private List<Machine> machines; // Liste pour stocker les machines
    private List<Harvester> harvesters;
    private List<Resource> inventory = new ArrayList<>();
  

    public Player(String name){
        this.machines = new ArrayList<>();
        this.harvesters = new ArrayList<>();
        this.name=name;
        this.level=1;
        this.xp=0;
        this.xpMax=100;
        this.inventaire=new Inventory();
        this.life=3;
        this.eat=5;
        this.argent=0;
        this.inventory = new ArrayList<>(); 
    }
    
    public void addMachineToInventory(Machine machine) {
        inventaire.addMachine(machine);
    }
    // Méthode pour ajouter une récolteuse
    public void addHarvesterToInventory(Harvester harvester) {
        inventaire.addHarvester(harvester);
    }
    public List<Machine> getMachines() {
        return inventaire.getMachines();
    }
   
    
    public List<Harvester> getHarvesters() {
        return inventaire.getHarvesters();
    }
    public void addInventory(Resource res) {
        boolean added = false;
    
        for (Resource invRes : inventory) {
            if (invRes.getName().equals(res.getName())) {
                invRes.setQuantity(invRes.getQuantity() + res.getQuantity());
                added = true;
                break;
            }
        }
    
        if (!added) {
            inventory.add(res.createCopy());
        }
        inventaire.addInventory(res);
    }
    

    public Inventory getInventoryObject() {
        return inventaire;
    }
   // Supprime une machine de l'inventaire
public void removeMachine(Machine machine) {
    machines.remove(machine);
}

// Supprime une récolteuse de l'inventaire
public void removeHarvester(Harvester harvester) {
    harvesters.remove(harvester);
}
   
    private int money;

    public int getMoney() {
        return money;
    }
    
    public void addMoney(int amount) {
        money += amount;
    }
    
    public int getLevel() {
        return level;
    }
    private void  LevelUp() {
        this.xp=this.xp%xpMax;
        this.xpMax*=2;
        level++;

        
    }
    

    public void upXp(int x){
        this.xp+=x;
        if(this.xp>=(xpMax)){
            LevelUp();
        }
    }

    public void ActionResource(){
        upXp(30);
    }

    

    
    public Recuperable[] getInventory(){
        return inventaire.getInventory();
    }
  

    public double getLife() {
        return life;
    }

    public void setLife(double life) {
        this.life = life;
    }

    public double getEat() {
        return eat;
    }

    public void setEat(double eat) {
        this.eat = eat;
    }

    public String getName() {
        return name;
    }

    public Inventory.Craft getCraftManager() {
        return inventaire.new Craft();
    }

   

   
    




}


