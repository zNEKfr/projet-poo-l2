 package world;

import java.awt.Point;
import java.util.Random;

import entities.Harvester;
import entities.Machine;
import resources.Coal;
import resources.Fiber;
import resources.Iron;
import resources.Resource;
import resources.Wood;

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
   public void generateMap(long seed) { // Ajout de la graine comme paramètre
    Random rand = new Random(seed); // Générateur aléatoire initialisé avec une graine

    // Étape 1 : Initialiser la carte avec des cases vides (sablet par défaut)
    for (int x = 0; x < width; x++) {
        for (int y = 0; y < height; y++) {
            grid[x][y] = new Cell(CellType.EMPTY); // Toutes les cases sont initialisées à "sablet"
            
        }
    }

    // Étape 2 : Ajouter des cases de type RESOURCE (grasst) pour 20% de la carte
    int resourceCells = (width * height) / 5; // 20% de la carte sera des "grasst"
    for (int i = 0; i < resourceCells; i++) {
        int x, y;
        do {
            x = rand.nextInt(width);
            y = rand.nextInt(height);
        } while (grid[x][y].getType() != CellType.EMPTY); // Assure que la case est vide (sablet)

        grid[x][y].setType(CellType.RESOURCE); // Change la case en "grasst"
    }


    // Étape 3 : Placer la case de démarrage (START)
    int startX, startY;
    do {
        
        startX = rand.nextInt(width);
        startY = rand.nextInt(height);
        setStartPosition(new Point(startX,startY));
    } while (grid[startX][startY].getType() != CellType.EMPTY); // START doit être placé sur une case "sablet"

    grid[startX][startY] = new Cell(CellType.PLAYER); // Le joueur commence ici
    grid[startX][startY].getType().create("kenz");
    System.out.println("Création du joueur, et position initiale" + startX + ", " + startY + ")");

    // Étape 4 : Placer la case du marché (MARKET)
    int marketX, marketY;
    do {
        Random random = new Random();
        int[] numbers = {0, 1};
        int randomIndex1 = random.nextInt(numbers.length);
        int randomIndex2 = random.nextInt(numbers.length);

        int randomNumber1 = numbers[randomIndex1];
        int randomNumber2=numbers[randomIndex2];

        if(randomNumber1==0&&randomNumber2==0){
            marketX = 0;
            marketY = rand.nextInt(height);
        }
        else if(randomNumber1==1&&randomNumber2==0){
            marketX = width-1;
            marketY = rand.nextInt(height);
        }
        else if(randomNumber1==0&&randomNumber2==1){
            marketY=0;
            marketX = rand.nextInt(width);
        }
        else {
        marketX = rand.nextInt(width);
        marketY = height-1;}

    } while (grid[marketX][marketY].getType() != CellType.EMPTY); // MARKET doit être placé sur une case "sablet"
    marketPosition = new Point(marketX, marketY); // Stocker la position du marché
    grid[marketX][marketY] = new Cell(CellType.MARKET);
    System.out.println("Marché placé à : (" + marketX + ", " + marketY + ")");
    
    

    Resource[] resources = {
        new Iron(10, 20), new Iron(10, 20), // 2 Fers
        new Wood(8, 15), new Wood(8, 15),  // 2 Bois
        new Coal(5, 10), new Coal(5, 10),  // 2 Charbons
        new Fiber(12, 25), new Fiber(12, 25) // 2 Fibres
    };

    for (Resource resource : resources) {
        int resourceX, resourceY;
        do {
            resourceX = rand.nextInt(width);
            resourceY = rand.nextInt(height);
        } while (grid[resourceX][resourceY].getType() != CellType.RESOURCE); // Les ressources ne peuvent être placées que sur du "grasst"

        // Associe la ressource à la cellule et change son type en fonction de la ressource
        if (resource instanceof Iron) {
            grid[resourceX][resourceY].setType(CellType.IRON);
            grid[resourceX][resourceY].setContent(resource);
            grid[resourceX][resourceY].getType().create(10, 20);

        } else if (resource instanceof Wood) {
            grid[resourceX][resourceY].setType(CellType.WOOD);
            grid[resourceX][resourceY].setContent(resource);
            grid[resourceX][resourceY].getType().create(10, 20);
            
            grid[resourceX][resourceY].getType().getContent().getClass();


        } else if (resource instanceof Coal) {
            grid[resourceX][resourceY].setType(CellType.COAL);
            grid[resourceX][resourceY].setContent(resource);
            grid[resourceX][resourceY].getType().create(10, 20);

        } else if (resource instanceof Fiber) {
            grid[resourceX][resourceY].setType(CellType.FIBER);
            grid[resourceX][resourceY].setContent(resource);
            grid[resourceX][resourceY].getType().create(10, 20);
        }

        System.out.println("Ressource placée : " + resource.getClass().getSimpleName() + " à (" + resourceX + ", " + resourceY + ")");
    }


    // Étape 6 : Placer une machine (MACHINE)

    int machineX, machineY;
    do {
        machineX = rand.nextInt(width);
        machineY = rand.nextInt(height);
    } while (grid[machineX][machineY].getType() != CellType.RESOURCE); // Les machines ne peuvent être placées que sur du "grasst"


    grid[machineX][machineY] = new Cell(CellType.MACHINE);
    grid[machineX][machineY].getType().create(10, 20);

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
        return cell.getType() == CellType.EMPTY;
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
    public boolean accesRessource(int x, int y){
        boolean temp;
        System.out.print(x+"explique"+y);
        return (Math.abs((playerPosition.x-x))<=1&&Math.abs((playerPosition.y-y))<=1);
    }
    public Resource findAdjacentResource(int x, int y) {
        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},  // Haut, Bas, Gauche, Droite
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1} // Diagonales
        };
    
        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];
    
            if (isWithinBounds(nx, ny)) { // Vérifie que la cellule est valide
                Cell adjacentCell = getCell(nx, ny);
                if (adjacentCell != null && adjacentCell.getContent() instanceof Resource resource) {
                    if (resource.getQuantity() > 0) {
                        System.out.println("[findAdjacentResource] Ressource trouvée : " + resource.getName() +
                                           " avec quantité " + resource.getQuantity());
                        return resource;
                    }
                }
            }
        }
    
        System.out.println("[findAdjacentResource] Aucune ressource valide adjacente détectée !");
        return null;
    }
    
    
     /**
     * Vérifie si les coordonnées sont dans les limites de la carte.
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    public boolean canPlaceHarvester(int x, int y) {
    if (!isWithinBounds(x, y)) return false;
    Cell cell = getCell(x, y);
    if (cell.getType() != CellType.EMPTY) return false;

    // Vérifie si la cellule est adjacente à une ressource
    for (int dx = -1; dx <= 1; dx++) {
        for (int dy = -1; dy <= 1; dy++) {
            if (dx == 0 && dy == 0) continue;
            int nx = x + dx, ny = y + dy;
            if (isWithinBounds(nx, ny)) {
                Cell adjacentCell = getCell(nx, ny);
                if (adjacentCell.getType().isResource()) return true;
            }
        }
    }
    return false;
}

public boolean canPlaceMachine(int x, int y) {
    return isWithinBounds(x, y) && getCell(x, y).getType() == CellType.EMPTY;
}

public void placeHarvester(int x, int y, Harvester harvester) {
    getCell(x, y).setType(CellType.HARVESTER);
    getCell(x, y).setContent(harvester);
}

public void placeMachine(int x, int y, Machine machine) {
    getCell(x, y).setType(CellType.MACHINE);
    getCell(x, y).setContent(machine);
}

  
}