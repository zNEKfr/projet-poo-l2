package main;

import entities.*;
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
    private Player player1;
    private Resource Inventaire[];
    // Images
    private Image grass = ImageLoader.getImage("grasst");
    private Image conveyor = ImageLoader.getImage("conveyor");
    private Image market = ImageLoader.getImage("market");
    private Image player = ImageLoader.getImage("Player");
    private Image sablet = ImageLoader.getImage("sablet");
    private Image steel = ImageLoader.getImage("steel");

    // Message temporaire
    private String takenResourceMessage = null; // Message à afficher temporairement
    private boolean showMessage = false; // Flag pour afficher le message
    private boolean showInventary=false;
    private boolean showUsine=false;
    private Timer messageTimer; // Timer pour gérer la durée d'affichage du message
    private Timer inventaryTimer;
    private InventoryPanel inventoryPanel;
    private FactoryPanel factoryPanel;
    

   
   
    public GameView(Map gameMap,Player player) {
        
        this.gameMap = gameMap;
        this.setPreferredSize(new Dimension(gameMap.getWidth() * cellSize, gameMap.getHeight() * cellSize));
        this.player1=player;
        setLayout(new GridBagLayout());

        // Créer InventoryPanel et définir ses dimensions
        inventoryPanel = new InventoryPanel(player,this);
        inventoryPanel.setPreferredSize(new Dimension(400, 400)); // Taille préférée de l'inventaire
        inventoryPanel.setBackground(Color.GRAY); // Fond gris
        factoryPanel=null;
        // Ajouter InventoryPanel avec des contraintes pour le centrer
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; // Colonne
        gbc.gridy = 0; // Ligne
        gbc.weightx = 1.0; // Étendre horizontalement
        gbc.weighty = 1.0; // Étendre verticalement
        gbc.anchor = GridBagConstraints.CENTER; // Centre
        gbc.fill = GridBagConstraints.NONE; // Ne pas étirer l'inventaire
        add(inventoryPanel, gbc);
        inventoryPanel.setVisible(false);
        



        // Thread pour la régénération des ressources
        new Thread(() -> {
            while (true) {
                regenerateResources();
                
                try {
                    Thread.sleep(1000); // Intervalle entre deux régénérations
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();



        
    }


    public void displayMarket(Market market,MarketPanel Market){
        Market.displayMarket();
        Market.setVisible(true);
    }

    public void displayFactory(Factory factory) {
        if (factoryPanel == null) {
            factoryPanel = new FactoryPanel(factory, this.player1);
            factoryPanel.setPreferredSize(new Dimension(600, 400));
            factoryPanel.setBackground(Color.GRAY);

            // Ajouter FactoryPanel
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.weightx = 1.0;
            gbc.weighty = 1.0;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.fill = GridBagConstraints.BOTH;
            add(factoryPanel, gbc);
        }

        factoryPanel.updateInventory(); // Mettre à jour l'inventaire de l'usine
        factoryPanel.setVisible(true);
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dessin de la carte
        for (int x = 0; x < gameMap.getWidth(); x++) {
            for (int y = 0; y < gameMap.getHeight(); y++) {
                Cell cell = gameMap.getCell(x, y);
                if (cell != null && cell.getImage() != null) {
                    g.drawImage(cell.getImage(), x * cellSize, y * cellSize, cellSize, cellSize, null);
                }

                // Affichage des ressources
                if (cell != null && cell.getType().isResource()) {
                    Resource resource = (Resource) cell.getType().getContent();
                    String quantity = String.valueOf(resource.getQuantity());
                    g.setColor(Color.RED);
                    g.drawString(quantity, x * cellSize + 5, y * cellSize -5);
                }
            }
        }

        // Affichage du message temporaire si nécessaire
        if (showMessage && takenResourceMessage != null) {
            g.setColor(Color.BLACK);
            g.drawString(takenResourceMessage, 20, 20); // Position du message
        }
        

    }

    /**
     * Méthode pour déclencher l'affichage d'un message temporaire.
     * 
     * @param message Le message à afficher
     */
    public void displayMessage(String message) {
        this.takenResourceMessage = message;
        this.showMessage = true;

        // Stoppe un éventuel timer existant
        if (messageTimer != null) {
            messageTimer.stop();
        }

        // Création d'un timer pour cacher le message après 5 secondes
        messageTimer = new Timer(5000, e -> {
            this.showMessage = false;
            this.takenResourceMessage = null;
            repaint(); // Mise à jour de l'affichage
        });
        messageTimer.setRepeats(false);
        messageTimer.start();

        repaint(); // Mise à jour immédiate de l'affichage
    }

   

    public void updateInventory(boolean state) {
            showInventary=state;
            System.out.println("la couleur du bool"+state);
            inventoryPanel.updateInventory();
            inventoryPanel.setVisible(state);
            repaint();
    }

    public void updateMarket(boolean state){

    }

    public void updateUsine(boolean state){
        
        factoryPanel.updateInventory();
        factoryPanel.setVisible(state);
        repaint();
    }

    

    /**
     * Régénère les ressources sur la carte.
     */
    private void regenerateResources() {
        for (int x = 0; x < gameMap.getWidth(); x++) {
            for (int y = 0; y < gameMap.getHeight(); y++) {
                Cell cell = gameMap.getCell(x, y);
                if (cell != null && cell.getType().isResource()) {
                    Resource resource = (Resource) cell.getType().getContent();
                    resource.regenerate();
                }
            }
        }
        repaint(); // Mise à ;jour de l'affichage
    }


    public void displayPlacementInterface(Player player, Machine machine) {
        JFrame placementFrame = new JFrame("Placement d'objet");
        placementFrame.setSize(400, 400);
        placementFrame.setLayout(new BorderLayout());
    
        JLabel instructionLabel = new JLabel("Cliquez sur une case valide pour placer l'objet.", SwingConstants.CENTER);
        placementFrame.add(instructionLabel, BorderLayout.NORTH);
    
        JPanel mapPanel = new JPanel(new GridLayout(gameMap.getHeight(), gameMap.getWidth()));
    
        for (int y = 0; y < gameMap.getHeight(); y++) {
            for (int x = 0; x < gameMap.getWidth(); x++) {
                JButton cellButton = new JButton();
                Cell cell = gameMap.getCell(x, y);
    
                if (cell != null) {
                    // Définir l'apparence du bouton en fonction de l'image de la cellule
                    ImageIcon icon = new ImageIcon(cell.getImage());
                    cellButton.setIcon(icon);
                    cellButton.setEnabled(canPlace(machine, x, y)); // Activer seulement si le placement est valide
                }
    
                int finalX = x;
                int finalY = y;
    
                // Ajout de l'action au clic sur le bouton
                cellButton.addActionListener(e -> {
                    placeMachine(player, machine, finalX, finalY);
                    placementFrame.dispose(); // Fermer la fenêtre de placement après l'action
                    repaint(); // Mettre à jour la vue
                });
    
                mapPanel.add(cellButton);
            }
        }
    
        placementFrame.add(mapPanel, BorderLayout.CENTER);
         placementFrame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // Réactiver l'inventaire après fermeture de la fenêtre de placement
                updateInventory(true);
            }
        });
        placementFrame.setVisible(true);
    }

    private boolean canPlace(Object machine, int x, int y) {
    Cell cell = gameMap.getCell(x, y);

    if (cell == null || cell.getType() != CellType.EMPTY) {
        return false; // La case doit être vide
    }

    if (machine instanceof Harvester) {
        // Une récolteuse doit être adjacente à une ressource
        return isAdjacentToResource(x, y);
    } else if (machine instanceof Machine) {
        // Une machine peut être placée sur n'importe quelle case vide
        return true;
    }

    return false;
}

private boolean isAdjacentToResource(int x, int y) {
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    for (int[] dir : directions) {
        int nx = x + dir[0];
        int ny = y + dir[1];

        if (gameMap.isAccessible(nx, ny)) {
            Cell adjacentCell = gameMap.getCell(nx, ny);
            if (adjacentCell != null && adjacentCell.getType().isResource()) {
                return true;
            }
        }
    }

    return false;
}

/**
 * Place une machine ou une récolteuse sur la carte.
 */
private void placeMachine(Player player, Machine machine, int x, int y) {
    Cell cell = gameMap.getCell(x, y);

    if (machine instanceof Harvester) {
        gameMap.setCell(x, y, CellType.HARVESTER, machine);
        cell.getType().create(machine);
        player.enleverInventory((Harvester) machine); // Supprime la récolteuse
        System.out.println("Récolteuse placée en (" + x + ", " + y + ")");
    } else if (machine instanceof Factory) {
        gameMap.setCell(x, y, CellType.FACTORY, machine);
        cell.getType().create(machine);
        player.enleverInventory((Factory) machine); // Supprime la machine
        System.out.println("Machine placée en (" + x + ", " + y + ")");
    }

    // Rafraîchir l'inventaire après le placement
    GameView gameView = this; // Obtenir la référence à GameView
    gameView.updateInventory(true);
}



    

    
    
    
}