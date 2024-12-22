package main;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import world.AlgoDéplacement;
import world.CellType;
import world.Map;


public class GameController {
    private Map gameMap;
    private GameView gameView;
    

    public GameController(Map gameMap, GameView gameView) {
        this.gameMap = gameMap;
        this.gameView = gameView;
        AlgoDéplacement.init(this.gameMap);
        gameView.setFocusable(true);
        gameView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
            }
        });

        gameView.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e) {
                mouseMove(e.getXOnScreen(),e.getYOnScreen());
                System.out.println("La souris est entrée sur le bouton !"+getxCell(e.getXOnScreen()));
                System.out.println("La souris est entrée sur le bouton !"+getyCell(e.getYOnScreen()));

            }
        }
            
        );
    }


    private int getxCell(int x){
        int k=0;
        while((x>32*k)){k++;}
        return k-2;
    }
    private int getyCell(int y){
        int k=0;
        while((y>32*k)){ k++;}
        return k-2;
        
    }

    private void mouseMove(int x, int y){
        
        int curentX=gameMap.getPositionPlayer().x;
        int curentY=gameMap.getPositionPlayer().y;

        int newX=getxCell(x);
        int newY=getyCell(y);
    
        List<int[]> chemin;
        
        System.out.println("aaaaa");
        if(gameMap.isAccessible(newX,newY)){
        System.out.println("letsgoooo");
        chemin=(ArrayList<int[]>) AlgoDéplacement.getChemin(gameMap,curentX,curentY,newX,newY);
        for (int[] position : chemin) {
            gameMap.getCell(curentX, curentY).setType(CellType.EMPTY);
            curentX=position[0];
            curentY=position[1];
            System.out.print(curentX+"    "+"   "+curentY);
            gameMap.getCell(curentX, curentY).setType(CellType.PLAYER);
            gameMap.setStartPosition(new java.awt.Point(curentX, curentY));
            gameView.repaint(); 
            try {
                
                Thread.sleep(800); // Attendre 1000 millisecondes (1 seconde)
            } catch (InterruptedException e) {
                e.printStackTrace(); // En cas d'interruption
            }}
        }
    }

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
