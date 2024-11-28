package main;

import world.Map;
import world.Cell;

import javax.swing.*;




import java.awt.*;

public class GameView extends JPanel {
    private Map gameMap;
  

    public GameView(Map gameMap) {
        this.gameMap = gameMap;
        this.setPreferredSize(new Dimension(800, 600));
        this.setBorder(BorderFactory.createEmptyBorder()); // Supprime les bordures
this.setLayout(null); // Désactive la gestion automatique des composants


    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        int cellSize = 32; // Taille de chaque cellule
        for (int x = 0; x < gameMap.getWidth(); x++) {
            for (int y = 0; y < gameMap.getHeight(); y++) {
                Cell cell = gameMap.getCell(x, y);
                if (cell != null && cell.getImage() != null) {
                    g.drawImage(cell.getImage(), x * cellSize, y * cellSize, cellSize, cellSize, null);
                }
            }
        }
         
    }
}
