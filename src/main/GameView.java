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
                
                if (cell.getType().isResource()) { // Une méthode pour vérifier si c'est une ressource
                    Resource resource = (Resource) cell.getType().getContent();
                    resource.regenerate(); // Appel à la régénérationssswwssswxsw'""
                    // Récupérer la quantité et l'afficher
                    String qtt = String.valueOf(resource.getQuantity());
                    g.setColor(Color.RED); // Différence de couleur pour Fiber
                    g.drawString(qtt, x * cellSize + 5, y * cellSize + 15);
}
                
            }
        }

        
        repaint();
    }

    

    public void OpperationRessource(Cell cellResources){
        if(cellResources.getType()==CellType.RESOURCE){
            switch(cellResources.getType()){
                case CellType.WOOD:
            }

            


        
        }
                
    }

}
