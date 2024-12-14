package world;

import java.awt.Point;
import java.util.Random;

public class Map {
    private int width;
    private int height;
    private Cell[][] grid;
    private Point playerPosition;
    private Point marketPosition;

    // Constructeur
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Cell[width][height];
        
    }
    

    public int getWidth() {
        return width;
    }


    public void setWidth(int width) {
        this.width = width;
    }


    public int getHeight() {
        return height;
    }


    public void setHeight(int height) {
        this.height = height;
    }


   // Génération de la carte
public void generateMap() {
    Random rand = new Random();

    // Initialiser les cases vides
    for (int x = 0; x < width; x++) {
        for (int y = 0; y < height; y++) {
            grid[x][y] = new Cell(CellType.EMPTY); // Cases vides par défaut
        }
    }



    // Placer la case du marché
    marketPosition = new Point(rand.nextInt(width), height - 1); // Toujours sur le bord
    grid[marketPosition.x][marketPosition.y] = new Cell(CellType.MARKET);

    // Ajouter des ressources aléatoires
    int resourceCount = (width * height) / 10; // 10% des cases sont des ressources
    for (int i = 0; i < resourceCount; i++) {
        int x, y;
        do {
            x = rand.nextInt(width);
            y = rand.nextInt(height);
        } while (grid[x][y].getType() != CellType.EMPTY);

        grid[x][y] = new Cell(CellType.RESOURCE);
    }

    playerPosition = new Point(rand.nextInt(width), rand.nextInt(height));
        grid[playerPosition.x][playerPosition.y] = new Cell(CellType.PLAYER);

    // Placer une machine
    int machineX, machineY;
    do {
        machineX = rand.nextInt(width);
        machineY = rand.nextInt(height);
    } while (grid[machineX][machineY].getType() != CellType.EMPTY);

    grid[machineX][machineY] = new Cell(CellType.MACHINE);
    System.out.println("Machine placée à : (" + machineX + ", " + machineY + ")");
}


    // Obtenir une case
    public Cell getCell(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return grid[x][y];
        }
        return null; // Hors de la carte
    }

    // Vérifier l'accessibilité
    public boolean isAccessible(int x, int y) {
        Cell cell = getCell(x, y);
        return cell != null && cell.getType() == CellType.EMPTY;
    }

    // Obtenir la position de départ
    public Point getPositionPlayer() {
        return this.playerPosition;
    }
    public Point getStartPosition() {
        return this.playerPosition;
    }
    public void setStartPosition(Point newPosition) {
        this.playerPosition = newPosition;
    }

    // Obtenir la position du marché
    public Point getMarketPosition() {
        return marketPosition;
    }
}
