package entities;



public class Player {
    private int level;
    private final String name;
    private int xp;
    private int xpMax;
    Inventory a;

    public Player(String name){
        this.name=name;
        this.level=1;
        this.xp=0;
        xpMax=1000;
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

   

     

    




}


