package main;

import entities.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Timer;
import resources.Resource;
import world.AlgoDéplacement;
import world.CellType;
import world.Map;


public class GameController {
    private Map gameMap;
    private GameView gameView;
    private Player player;
    private Resource[] Inventory;
    

    public GameController(Map gameMap, GameView gameView, Player player) {
        
        this.gameMap = gameMap;
        this.gameView = gameView;
        AlgoDéplacement.init(this.gameMap);
        this.player=player;
        this.Inventory = this.player.getInventory();
        gameView.setFocusable(true);
        gameView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                
                handleKeyPress(e.getKeyCode());
                AlgoDéplacement.init(gameMap);
            }
        });

        gameView.addMouseListener(new MouseAdapter(){
            @Override
            
            public void mouseClicked(MouseEvent e) {
                mouseMove(e.getX(),e.getY());
                AlgoDéplacement.init(gameMap);
                CollectRessource(e.getX(),e.getY());
                

            }
        }
            
        );
    }


    private int getxCell(int x){
        int k=0;
        while((x>32*k)){k++;}
        return k-1;
    }
    private int getyCell(int y){
        int k=0;
        while((y>32*k)){ k++;}
        return k-1;
        
    }
    //Souris listener
    private void  mouseMove(int x, int y){
        
        int curentX=gameMap.getPositionPlayer().x;
        int curentY=gameMap.getPositionPlayer().y;

        int newX=getxCell(x);
        int newY=getyCell(y);
    
        List<int[]> chemin;
        
        if(gameMap.isAccessible(newX,newY)){
        chemin=(ArrayList<int[]>) AlgoDéplacement.getChemin(gameMap,curentX,curentY,newX,newY);
        animerDeplacement(chemin);
        }
    }

    private void animerDeplacement(List<int[]> chemin) {
        int[] currentIndex = {0}; // Indice de la position actuelle dans le chemin
    
        // Utiliser un Timer pour gérer les déplacements à intervalles réguliers
        Timer timer = new Timer(300, e -> {
            if (currentIndex[0] < chemin.size()) {
                int[] position = chemin.get(currentIndex[0]);
    
                // Mettre à jour la position du joueur
                int curentX = position[0];
                int curentY = position[1];
    
                gameMap.getCell(gameMap.getPositionPlayer().x, gameMap.getPositionPlayer().y).setType(CellType.EMPTY);
                gameMap.getCell(curentX, curentY).setType(CellType.PLAYER);
                gameMap.setStartPosition(new java.awt.Point(curentX, curentY));
                gameView.repaint();
    
                // Passer à la prochaine position
                currentIndex[0]++;
            } else {
                ((Timer) e.getSource()).stop(); // Arrêter le timer une fois terminé
            }
        });
    
        timer.start(); // Démarrer l'animation
    }

    private void CollectRessource(int x, int y){

        boolean accesToRessource=gameMap.accesRessource(getxCell(x), getyCell(y))&&((gameMap.getCell(getxCell(x), getyCell(y)).getType()==CellType.WOOD)||(gameMap.getCell(getxCell(x), getyCell(y)).getType()==CellType.FIBER)||(gameMap.getCell(getxCell(x), getyCell(y)).getType()==CellType.IRON)||(gameMap.getCell(getxCell(x), getyCell(y)).getType()==CellType.COAL));
        if(accesToRessource){
            Resource resource= (Resource)gameMap.getCell(getxCell(x), getyCell(y)).getType().getContent();
            gameView.displayMessage("Vous avez pris "+resource.getQuantity()+ " unité de "+resource.getName());
            player.addInventory(resource);
            this.Inventory = this.player.getInventory();
            System.out.println(" Taille du tableau "+ Inventory.length);
                for(int i=0;i<Inventory.length;i++){
                    System.out.println("il sagit de cette resource :"+Inventory[i].getName()+"avec une  quantité de :"+Inventory[i].getQuantity());

                }
                gameView.displayInventaire(Inventory);
            resource.giveRessource();
            
        }
    }



    //Key Board listener
    private void handleKeyPress(int keyCode) {
        int playerX = (int) gameMap.getStartPosition().getX();
        int playerY = (int) gameMap.getStartPosition().getY();

        int newX = playerX;
        int newY = playerY;

        switch (keyCode) {
            case KeyEvent.VK_LEFT -> newX--;
            case KeyEvent.VK_RIGHT -> newX++;
            case KeyEvent.VK_UP -> newY--;
            case KeyEvent.VK_DOWN -> newY++;
        }

        if (gameMap.isAccessible(newX, newY)) {
            gameMap.getCell(playerX, playerY).setType(CellType.EMPTY);
            gameMap.getCell(newX, newY).setType(CellType.PLAYER);
            gameMap.setStartPosition(new java.awt.Point(newX, newY));
            gameView.repaint(); // Demander à la vue de se redessiner
        }
    }

   
}
