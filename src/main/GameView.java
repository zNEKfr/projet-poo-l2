package main;

import java.awt.*;
import javax.swing.*;
import main.utils.ImageLoader;
import resources.*;
import world.Cell;
import world.CellType;
import world.Map;

public class GameView extends JPanel {
    private Map gameMap;
    private int cellSize = 32;
    Image grass= ImageLoader.getImage("grasst");
    Image conveyor= ImageLoader.getImage("conveyor");
    Image market= ImageLoader.getImage("market");
    Image Player= ImageLoader.getImage("Player");
    Image sablet= ImageLoader.getImage("sablet");
    Image steel= ImageLoader.getImage("steel");

    public GameView(Map gameMap) {
        this.gameMap = gameMap;
        this.setPreferredSize(new Dimension(gameMap.getWidth() * cellSize, gameMap.getHeight() * cellSize));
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
                if (cell.getType() == CellType.WOOD) {
                
                    Resource content = (Resource)cell.getType().getContent();
                    if (content instanceof Wood) {
                            Wood resource = (Wood) content;
                            resource.regenerate();
                            String qtt=String.valueOf(resource.getQuantity());
                            g.setColor(Color.BLACK); // Couleur du texte
                            g.drawString(qtt, x * cellSize + 5, y * cellSize + 15);

                    } 
                 }
                 if (cell.getType() == CellType.COAL) {
                
                    Resource content = (Resource)cell.getType().getContent();
                    if (content instanceof Coal) {
                            Coal resource = (Coal) content;
                            resource.regenerate();
                            String qtt=String.valueOf(resource.getQuantity());
                            g.setColor(Color.BLACK); // Couleur du texte
                            g.drawString(qtt, x * cellSize + 5, y * cellSize + 15);

                    } 
                 }
                 if (cell.getType() == CellType.IRON) {
                
                    Resource content = (Resource)cell.getType().getContent();
                    if (content instanceof Iron) {
                            Iron resource = (Iron) content;
                            resource.regenerate();
                            String qtt=String.valueOf(resource.getQuantity());
                            g.setColor(Color.BLACK); // Couleur du texte
                            g.drawString(qtt, x * cellSize + 5, y * cellSize + 15);

                    } 
                 }
                 if (cell.getType() == CellType.FIBER) {
                
                    Resource content = (Resource)cell.getType().getContent();
                    if (content instanceof Fiber) {
                            Fiber resource = (Fiber) content;
                            resource.regenerate();
                            String qtt=String.valueOf(resource.getQuantity());
                            g.setColor(Color.BLACK); // Couleur du texte
                            g.drawString(qtt, x * cellSize + 5, y * cellSize + 15);

                    } 
                 }
                
            }
        }
        repaint();
    }

}
