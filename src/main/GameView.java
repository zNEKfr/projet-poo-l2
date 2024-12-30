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
    private Timer messageTimer; // Timer pour gérer la durée d'affichage du message
    private Timer inventaryTimer;
    private InventoryPanel inventoryPanel;

   

    public GameView(Map gameMap,Player player) {
        this.gameMap = gameMap;
        this.setPreferredSize(new Dimension(gameMap.getWidth() * cellSize, gameMap.getHeight() * cellSize));
        this.player1=player;
        
        setLayout(new GridBagLayout());

        // Créer InventoryPanel et définir ses dimensions
        inventoryPanel = new InventoryPanel(player);
        inventoryPanel.setPreferredSize(new Dimension(400, 400)); // Taille préférée de l'inventaire
        inventoryPanel.setBackground(Color.GRAY); // Fond gris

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
        if(this.showInventary){
                for(int i=0;i<Inventaire.length;i++){
            
                g.setColor(Color.BLACK);
                String InventaireEachRessource="Vous avez "+String.valueOf(Inventaire[i].getQuantity())+" de "+(Inventaire[i].getName());
                g.drawString(InventaireEachRessource, 20, 40*(i+2));
                g.drawImage(Inventaire[i].getImage(),30,40*(i+2),20,20,null);
            }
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

    /*public void displayInventaire(Resource[] tab, boolean actif) {
        if(actif){
            showInventary=actif;
        inventaryTimer= new Timer(1000, e -> {
            Inventaire=player1.getInventory();
            repaint(); // Mise à jour de l'affichage
        });
        this.inventaryTimer.setRepeats(true);
        this.inventaryTimer.start();

        repaint(); // Mise à jour immédiate de l'affichage
        }
        else{
            showInventary=actif;
            this.inventaryTimer.stop();
            repaint();
        }
    }*/

    public void updateInventory(boolean state) {
            showInventary=state;
            
            inventoryPanel.updateInventory();
            inventoryPanel.setVisible(state);

            
            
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
                    System.out.println(resource.getName()+"...... ");
                    resource.regenerate();
                }
            }
        }
        repaint(); // Mise à jour de l'affichage
    }

    
}