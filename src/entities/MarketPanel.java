package entities;

import java.awt.*;
import java.util.Map;
import javax.swing.*;
import main.Recuperable;

public class MarketPanel extends JPanel {
    private Player player;
    private Market market;

    public MarketPanel(Player player, Market market) {
        this.player = player;
        this.market = market;
    }

    public void displayMarket() {
        JFrame marketFrame = new JFrame("Marché");
        marketFrame.setSize(800, 600);
        marketFrame.setLayout(new BorderLayout());

        // Affiche l'argent du joueur
        JLabel moneyLabel = new JLabel("Argent : " + player.getMoney() + " pièces");
        marketFrame.add(moneyLabel, BorderLayout.NORTH);

        // Panneau pour vendre des ressources
        JPanel sellPanel = createSellPanel(moneyLabel);

        // Panneau pour acheter des machines
        JPanel buyPanel = createBuyPanel(moneyLabel);

        marketFrame.add(sellPanel, BorderLayout.CENTER);
        marketFrame.add(buyPanel, BorderLayout.SOUTH);
        marketFrame.setVisible(true);
    }

    private JPanel createSellPanel(JLabel moneyLabel) {
        JPanel sellPanel = new JPanel(new GridLayout(0, 5, 5, 5));
        sellPanel.setBorder(BorderFactory.createTitledBorder("Vendre des ressources"));

        for (Recuperable resource : player.getInventory()) {
            JLabel imageLabel = new JLabel(new ImageIcon(resource.getImage()));
            JLabel nameLabel = new JLabel(resource.getName());
            JLabel stockLabel = new JLabel("Stock : " + resource.getQuantity());
            JTextField quantityField = new JTextField("0", 5);
            JButton sellButton = new JButton("Vendre");

            sellButton.addActionListener(e -> {
                try {
                    int quantity = Integer.parseInt(quantityField.getText());
                    int earnedMoney = market.sellResource(resource, quantity);
                    player.addMoney(earnedMoney);
                    resource.setQuantity(resource.getQuantity() - quantity);

                    // Mettre à jour l'interface
                    moneyLabel.setText("Argent : " + player.getMoney() + " pièces");
                    stockLabel.setText("Stock : " + resource.getQuantity());
                    JOptionPane.showMessageDialog(this, "Vous avez vendu " + quantity + " " + resource.getName() + " pour " + earnedMoney + " pièces !");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, "Quantité invalide !");
                }
            });

            sellPanel.add(imageLabel);
            sellPanel.add(nameLabel);
            sellPanel.add(stockLabel);
            sellPanel.add(quantityField);
            sellPanel.add(sellButton);
        }

        return sellPanel;
    }

    private JPanel createBuyPanel(JLabel moneyLabel) {
        JPanel buyPanel = new JPanel(new GridLayout(0, 2));
        buyPanel.setBorder(BorderFactory.createTitledBorder("Acheter des machines"));

        for (Map.Entry<String, Integer> entry : market.getMachinePrices().entrySet()) {
            String machineName = entry.getKey();
            int price = entry.getValue();

            JLabel machineLabel = new JLabel(machineName + " - " + price + " pièces");
            JButton buyButton = new JButton("Acheter");

            buyButton.addActionListener(e -> {
                if (market.canBuyMachine(machineName, player.getMoney())) {
                    market.transaction(machineName);
                    player.addMoney(-price);
                    moneyLabel.setText("Argent : " + player.getMoney() + " pièces");
                    JOptionPane.showMessageDialog(this, "Vous avez acheté : " + machineName);
                } else {
                    JOptionPane.showMessageDialog(this, "Pas assez d'argent !");
                }
            });

            buyPanel.add(machineLabel);
            buyPanel.add(buyButton);
        }

        return buyPanel;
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
}
