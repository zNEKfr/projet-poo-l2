package entities;

import javax.swing.text.Position;
import main.Recuperable;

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
    private int money;
    private Position player;

    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.xp = 0;
        this.xpMax = 100;
        this.inventaire = new Inventory();
        this.life = 3;
        this.eat = 5;
        this.money = 0;
    }

    public Position getPlayerPosition() {
        return player;
    }

    public void setPlayerPosition(Position player) {
        this.player = player;
    }

   
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public int getLevel() {
        return level;
    }

    private void LevelUp() {
        this.xp = this.xp % xpMax;
        this.xpMax *= 2;
        level++;
    }

    public void upXp(int x) {
        this.xp += x;
        if (this.xp >= xpMax) {
            LevelUp();
        }
    }

    public void ActionResource() {
        upXp(30);
    }

    public void addInventory(Recuperable res) {
        inventaire.addInventory(res);
    }

    public boolean enleverInventory(Recuperable res) {
        return inventaire.enleverInventory(res);
    }

    public Recuperable[] getInventory() {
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
