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
import world.Cell;
import world.CellType;
import world.Map;


public class GameController {
    private Map gameMap;
    private GameView gameView;
    private Player player;
    private Recuperable[] Inventory;
    public boolean QPress;
    private Market market;
    private MarketPanel Market;
    private Factory fact;

    public GameController(Map gameMap, GameView gameView, Player player) {
        
        this.gameMap = gameMap;
        this.gameView = gameView;
        AlgoDéplacement.init(this.gameMap);
        this.player=player;
        this.Inventory = this.player.getInventory();
        this.QPress=false;
        this.market = new Market(player); 
        this.Market=new MarketPanel(this.player, this.market);
        this.fact=new Factory("Usine",1,this.player);
        gameView.setFocusable(true);
        gameView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int cellX = getxCell(e.getX());
                int cellY = getyCell(e.getY());

               // Position actuelle du joueur
    int playerX = (int) gameMap.getPositionPlayer().getX();
    int playerY = (int) gameMap.getPositionPlayer().getY();

    // Position du marché
    int marketX = (int) gameMap.getMarketPosition().getX();
    int marketY = (int) gameMap.getMarketPosition().getY();

    int factoryX=(int) gameMap.getMachinePos().getX();
    int factoryY=(int) gameMap.getMachinePos().getY();
    Factory clickedFactory = gameMap.getFactoryAtPosition(cellX, cellY);
    
    // Vérifie si le joueur est adjacent au marché
    if (Math.abs(playerX - marketX) <= 1 && Math.abs(playerY - marketY) <= 1) {
        openMarketInterface(); // Le joueur est adjacent au marché, ouvre l'interface
    } 
    if (clickedFactory != null && Math.abs(playerX - cellX) <= 1 && Math.abs(playerY - cellY) <= 1) {
        openFactoryInterface(clickedFactory); // Ouvrir l'interface pour cette Factory
    } 
    else {
        // Autres actions comme déplacement ou collecte de ressources
        mouseMove(e.getX(), e.getY());
        CollectRessource(e.getX(), e.getY());
    }
                                }

    private void openMarketInterface() {
        gameView.displayMarket(market,Market); // Affiche le marché via GameView
            }
    
                               
        });

        
        gameView.setFocusable(true);
        gameView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                
                handleKeyPress(e.getKeyCode());
                AlgoDéplacement.init(gameMap);
                inventaryKeyPress(e.getKeyCode());
                usineKeyPress(e.getKeyCode());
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

    private void openFactoryInterface(Factory factory) {
        gameView.displayFactory(factory); // Transmettre la Factory à afficher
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

    private void CollectRessource(int x, int y) {
        int cellX = getxCell(x);
        int cellY = getyCell(y);
        Cell cell = gameMap.getCell(cellX, cellY);

        if (cell != null) {
            CellType cellType = cell.getType();
            boolean accesToRessource = gameMap.accesRessource(cellX, cellY) &&
                                       (cellType == CellType.WOOD || cellType == CellType.FIBER || 
                                        cellType == CellType.IRON || cellType == CellType.COAL);

            if (accesToRessource) {
                Resource resource = (Resource) cell.getType().getContent();
                gameView.displayMessage("Vous avez pris " + resource.getQuantity() + " unité de " + resource.getName());
                player.addInventory(resource);
                resource.giveRessource();
            }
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

    public void inventaryKeyPress(int keyCode){
        if(!QPress&&keyCode==KeyEvent.VK_I){
            System.out.println("on y est");
            QPress=true;
            gameView.updateInventory(QPress);
        }
        else if ((QPress&&keyCode==KeyEvent.VK_I)|keyCode==KeyEvent.VK_ESCAPE) {
            QPress=false;
            gameView.updateInventory(QPress);
        }

        }

    public void usineKeyPress(int keyCode){
        if(keyCode==KeyEvent.VK_ESCAPE){
            gameView.updateUsine(false);
        }
    }
    }



