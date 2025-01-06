package main;

import entities.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.Timer;
import main.utils.GameSaveManager;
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

    public GameController(Map gameMap, GameView gameView, Player player) {
        this.gameMap = gameMap;
        this.gameView = gameView;
        AlgoDéplacement.init(this.gameMap);
        this.player = player;
        this.Inventory = this.player.getInventory();
        this.QPress = false;
        this.market = new Market(player);
        this.Market = new MarketPanel(this.player, this.market);

        gameView.setFocusable(true);

        // Gestion des clics de la souris
        gameView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int cellX = getxCell(e.getX());
                int cellY = getyCell(e.getY());

                // Position actuelle du joueur
                int playerX = (int) gameMap.getPositionPlayer().getX();
                int playerY = (int) gameMap.getPositionPlayer().getY();

                // Vérifie si la cellule contient une Factory
                Factory clickedFactory = gameMap.getFactoryAtPosition(cellX, cellY);

                // Vérifie si le joueur est adjacent au marché
                if (Math.abs(playerX - cellX) <= 1 && Math.abs(playerY - cellY) <= 1) {
                    Cell clickedCell = gameMap.getCell(cellX, cellY);

                    if (clickedCell.getType() == CellType.MARKET) {
                        openMarketInterface(); // Ouvrir le marché
                    } else if (clickedFactory != null) {
                        openFactoryInterface(clickedFactory); // Ouvrir l'interface de la Factory
                    } 
                    else if (clickedCell.getType() == CellType.HARVESTER) {
                        openRecolteuseInterface((Harvester)clickedCell.getContent());
                    }else {
                        mouseMove(e.getX(), e.getY());
                        CollectRessource(e.getX(), e.getY());
                    }
                } else {
                    // Mouvement du joueur ou collecte de ressources
                    mouseMove(e.getX(), e.getY());
                    CollectRessource(e.getX(), e.getY());
                }
            }
        });

        // Gestion des touches
        gameView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
                AlgoDéplacement.init(gameMap);
                inventaryKeyPress(e.getKeyCode());

                if (e.getKeyCode() == KeyEvent.VK_S) {
                    GameSaveManager.saveGame(player, new Market(player), gameMap);
                    System.out.println("Partie sauvegardée !");
        }
               
            }

            
        });
    }

   public void openRecolteuseInterface(Harvester harvester) {
    HarvesterPanel panel = harvester.getPanel(); // Obtenir le panneau associé
    gameView.displayRecolteuse(harvester);
   
}


    // Ouvrir le panneau du marché
    private void openMarketInterface() {
        gameView.displayMarket(market, Market);
    }

    // Ouvrir l'interface d'une Factory spécifique
    private void openFactoryInterface(Factory factory) {
        gameView.displayFactory(factory);
    }

    private int getxCell(int x) {
        return x / 32; // 32 est la taille de chaque cellule
    }

    private int getyCell(int y) {
        return y / 32;
    }

    // Mouvement du joueur
    private void mouseMove(int x, int y) {
        int curentX = gameMap.getPositionPlayer().x;
        int curentY = gameMap.getPositionPlayer().y;

        int newX = getxCell(x);
        int newY = getyCell(y);

        List<int[]> chemin;

        if (gameMap.isAccessible(newX, newY)) {
            chemin = (ArrayList<int[]>) AlgoDéplacement.getChemin(gameMap, curentX, curentY, newX, newY);
            animerDeplacement(chemin);
        }
    }

    private void animerDeplacement(List<int[]> chemin) {
        int[] currentIndex = {0}; // Indice de la position actuelle dans le chemin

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

    // Collecte de ressources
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
                Resource resource = (Resource) cell.getContent();
                gameView.displayMessage("Vous avez pris " + resource.getQuantity() + " unité de " + resource.getName());
                player.addInventory(resource);
                resource.giveRessource();
            }
        }
    }

    // Gestion des touches
    private void handleKeyPress(int keyCode) {
        int playerX = (int) gameMap.getPositionPlayer().getX();
        int playerY = (int) gameMap.getPositionPlayer().getY();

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

    public void inventaryKeyPress(int keyCode) {
        if (!QPress && keyCode == KeyEvent.VK_I) {
            QPress = true;
            gameView.updateInventory(QPress);
        } else if ((QPress && keyCode == KeyEvent.VK_I) || keyCode == KeyEvent.VK_ESCAPE) {
            QPress = false;
            gameView.updateInventory(QPress);
        }
    }

    
}
