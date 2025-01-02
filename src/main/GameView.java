package main;

import entities.*;
import java.awt.*;
import javax.swing.*;
import main.utils.ImageLoader;
import resources.*;
import world.Cell;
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
        inventoryPanel = new InventoryPanel(player);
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
        Market.displayMarket(player1, market);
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

    
    
    
}