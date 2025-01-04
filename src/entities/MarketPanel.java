package entities;
import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import main.*;
import main.utils.ImageLoader;
import resources.Coal;
import resources.Fiber;
import resources.Iron;
import resources.Resource;
import resources.Wood;

public class MarketPanel extends JPanel{

    private Player player;
    private Market market;
    public MarketPanel(Player player,Market market){
        this.player=player;
        this.market=market;
    }
    
    public void displayMarket(Player player, Market market) {
        JFrame marketFrame = new JFrame("Marché");
        marketFrame.setSize(400, 500);
        marketFrame.setLayout(new BorderLayout());
        
    
        // Affiche l'argent du joueur en haut
        JLabel moneyLabel = new JLabel("Argent : " + this.player.getMoney() + " pièces");
        marketFrame.add(moneyLabel, BorderLayout.NORTH);
    
       JPanel sellPanel = new JPanel(new GridLayout(0, 5, 5, 5)); // 5 colonnes : image, nom, stock, champ, bouton
        sellPanel.setBorder(BorderFactory.createTitledBorder("Vendre des ressources"));

        // Parcourt toutes les ressources dans l'inventaire du joueur
    for (Recuperable resource : this.player.getInventory()) {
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
            int earnedMoney = this.market.sellResource(resource, quantity, resource.getQuantity());
            this.player.addMoney(earnedMoney); // Ajoute l'argent gagné au joueur
            resource.setQuantity(resource.getQuantity() - quantity); // Met à jour la quantité dans l'inventaire

            // Met à jour l'interface (argent et stock)
            moneyLabel.setText("Argent : " + this.player.getMoney() + " pièces");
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
        for (java.util.Map.Entry<String, Integer> entry : this.market.getMachinePrices().entrySet()) {
            String machineName = entry.getKey();
            int price = entry.getValue();
    
            JLabel machineLabel = new JLabel(machineName + " - " + price + " pièces");
            machineLabel.setToolTipText(getMachineDescription(machineName)); // Ajoute une description
            JButton buyButton = new JButton("Acheter");
            
            buyButton.addActionListener(e -> {
                if (this.market.buyMachine(machineName, this.player.getMoney())) {
                    this.player.addMoney(-price); // Déduit le prix du joueur
                    moneyLabel.setText("Argent : " + player.getMoney() + " pièces"); // Met à jour l'argent
                    System.out.println(machineName);
                    this.market.transaction(machineName);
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

for (java.util.Map.Entry<String, Integer> entry : this.market.getMachinePrices().entrySet()) {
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

            if (quantity <= 0 || totalPrice > this.player.getMoney()) {
                JOptionPane.showMessageDialog(marketFrame, "Quantité invalide ou pas assez d'argent !");
                return;
            }

            // Déduire l'argent et ajouter les ressources au joueur
            this.player.addMoney(-totalPrice);
            Resource resource = createResource(resourceName, quantity); // Crée une ressource
            this.player.addInventory(resource); // Ajoute la ressource à l'inventaire

            // Met à jour l'interface
            moneyLabel.setText("Argent : " + this.player.getMoney() + " pièces");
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
