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
                    resource.regenerate();
                }
            }
        }
        repaint(); // Mise à jour de l'affichage
    }

    public void displayMarket(Player player, Market market) {
        JFrame marketFrame = new JFrame("Marché");
        marketFrame.setSize(400, 500);
        marketFrame.setLayout(new BorderLayout());
        
    
        // Affiche l'argent du joueur en haut
        JLabel moneyLabel = new JLabel("Argent : " + player.getMoney() + " pièces");
        marketFrame.add(moneyLabel, BorderLayout.NORTH);
    
       JPanel sellPanel = new JPanel(new GridLayout(0, 5, 5, 5)); // 5 colonnes : image, nom, stock, champ, bouton
sellPanel.setBorder(BorderFactory.createTitledBorder("Vendre des ressources"));

// Parcourt toutes les ressources dans l'inventaire du joueur
for (Recuperable resource : player.getInventory()) {
    // Image de la ressource
    JLabel imageLabel = new JLabel(new ImageIcon(resource.getImage()));

    // Nom de la ressource
    JLabel nameLabel = new JLabel(resource.getName());

    // Quantité en stock
    JLabel stockLabel = new JLabel("Stock : " + resource.getQuantity());

    // Champ pour entrer la quantité à vendre
    JTextField quantityField = new JTextField("0", 5);

    // Bouton "Vendre"
    JButton sellButton = new JButton("Vendre");
    sellButton.addActionListener(e -> {
        try {
            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity <= 0 || quantity > resource.getQuantity()) {
                JOptionPane.showMessageDialog(marketFrame, "Quantité invalide !");
                return;
            }
            int earnedMoney = market.sellResource(resource.getName(), quantity, resource.getQuantity());
            player.addMoney(earnedMoney); // Ajoute l'argent gagné au joueur
            resource.setQuantity(resource.getQuantity() - quantity); // Met à jour la quantité dans l'inventaire

            // Met à jour l'interface (argent et stock)
            moneyLabel.setText("Argent : " + player.getMoney() + " pièces");
            stockLabel.setText("Stock : " + resource.getQuantity());
            quantityField.setText("0"); // Réinitialise le champ
            JOptionPane.showMessageDialog(marketFrame, "Vous avez vendu " + quantity + " " + resource.getName() + " pour " + earnedMoney + " pièces !");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(marketFrame, "Entrez une quantité valide !");
        }
    });

    // Ajoute les composants au panneau
    sellPanel.add(imageLabel);  // Image
    sellPanel.add(nameLabel);   // Nom
    sellPanel.add(stockLabel);  // Stock
    sellPanel.add(quantityField); // Champ de texte
    sellPanel.add(sellButton);  // Bouton
}

    
        // Panneau pour acheter des machines
        JPanel buyPanel = new JPanel(new GridLayout(0, 2));
        buyPanel.setBorder(BorderFactory.createTitledBorder("Acheter des machines"));
        for (java.util.Map.Entry<String, Integer> entry : market.getMachinePrices().entrySet()) {
            String machineName = entry.getKey();
            int price = entry.getValue();
    
            JLabel machineLabel = new JLabel(machineName + " - " + price + " pièces");
            machineLabel.setToolTipText(getMachineDescription(machineName)); // Ajoute une description
            JButton buyButton = new JButton("Acheter");
            
            buyButton.addActionListener(e -> {
                if (market.buyMachine(machineName, player.getMoney())) {
                    player.addMoney(-price); // Déduit le prix du joueur
                    moneyLabel.setText("Argent : " + player.getMoney() + " pièces"); // Met à jour l'argent
                    JOptionPane.showMessageDialog(marketFrame, "Vous avez acheté : " + machineName);
                } else {
                    JOptionPane.showMessageDialog(marketFrame, "Pas assez d'argent !");
                }
            });
    
            buyPanel.add(machineLabel);
            buyPanel.add(buyButton);
        }
        sellPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Marges autour du panneau "Vendre"
buyPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));  // Marges autour du panneau "Acheter"
sellPanel.setBorder(BorderFactory.createTitledBorder("Vendre des ressources"));
buyPanel.setBorder(BorderFactory.createTitledBorder("Acheter des machines"));
JPanel moneyPanel = new JPanel();
moneyPanel.setLayout(new BorderLayout());
moneyPanel.add(moneyLabel, BorderLayout.CENTER); // Ajoute le label d'argent au centre
moneyPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Ajoute un espace autour
marketFrame.add(moneyPanel, BorderLayout.NORTH);

        // Ajouter les panneaux au frame
        marketFrame.add(sellPanel, BorderLayout.CENTER);
        marketFrame.add(buyPanel, BorderLayout.SOUTH);
    
        marketFrame.setVisible(true);
        // Panneau pour acheter des ressources
JPanel resourceBuyPanel = new JPanel(new GridLayout(0, 4, 5, 5)); // 4 colonnes : image, nom, champ, bouton
resourceBuyPanel.setBorder(BorderFactory.createTitledBorder("Acheter des ressources"));

for (java.util.Map.Entry<String, Integer> entry : market.getMachinePrices().entrySet()) {
    String resourceName = entry.getKey();
    int pricePerUnit = entry.getValue();

    // Image de la ressource
    JLabel imageLabel = new JLabel(new ImageIcon(ImageLoader.getImage(resourceName.toLowerCase())));

    // Nom de la ressource avec prix unitaire
    JLabel nameLabel = new JLabel(resourceName + " - " + pricePerUnit + " pièces/unité");

    // Champ pour entrer la quantité à acheter
    JTextField quantityField = new JTextField("0", 5);

    // Bouton "Acheter"
    JButton buyButton = new JButton("Acheter");
    buyButton.addActionListener(e -> {
        try {
            int quantity = Integer.parseInt(quantityField.getText());
            int totalPrice = quantity * pricePerUnit;

            if (quantity <= 0 || totalPrice > player.getMoney()) {
                JOptionPane.showMessageDialog(marketFrame, "Quantité invalide ou pas assez d'argent !");
                return;
            }

            // Déduire l'argent et ajouter les ressources au joueur
            player.addMoney(-totalPrice);
            Resource resource = createResource(resourceName, quantity); // Crée une ressource
            player.addInventory(resource); // Ajoute la ressource à l'inventaire

            // Met à jour l'interface
            moneyLabel.setText("Argent : " + player.getMoney() + " pièces");
            quantityField.setText("0"); // Réinitialise le champ
            JOptionPane.showMessageDialog(marketFrame, "Vous avez acheté " + quantity + " " + resourceName + " pour " + totalPrice + " pièces !");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(marketFrame, "Entrez une quantité valide !");
        }
    });

    // Ajoute les composants au panneau
    resourceBuyPanel.add(imageLabel);
    resourceBuyPanel.add(nameLabel);
    resourceBuyPanel.add(quantityField);
    resourceBuyPanel.add(buyButton);
}


    }
    private String getMachineDescription(String machineName) {
        return switch (machineName) {
            case "Harvester XL" -> "Harvester avec une grande capacité.";
            case "Harvester Rapide" -> "Harvester qui récolte plus rapidement.";
            case "Factory Fragile" -> "Factory moins chère mais nécessitant des réparations.";
            case "Factory Polyvalente" -> "Factory configurable pour plusieurs recettes.";
            default -> "Machine standard.";
        };
    }
    private Resource createResource(String resourceName, int quantity) {
        return switch (resourceName) {
            case "Iron" -> new Iron(quantity);
            case "Wood" -> new Wood(quantity);
            case "Coal" -> new Coal(quantity);
            case "Fiber" -> new Fiber(quantity);
            default -> null;
        };
    }
    
}