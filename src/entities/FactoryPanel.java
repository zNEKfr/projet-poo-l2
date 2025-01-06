package entities;

import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import main.Armes.*;
import main.Recuperable;

public class FactoryPanel extends JPanel {
    private Factory factory; // La Factory associée
    private Player player; // Le joueur
    private JPanel inventorySection; // Section de l'inventaire interne de la Factory
    private JPanel recipeSection; // Section pour afficher les recettes disponibles
    private JLabel capacityLabel; // Label pour afficher la capacité de l'inventaire
    private JPanel playerInventorySection; // Section pour afficher l'inventaire du joueur
    private JLabel craftingStatusLabel; // Statut du crafting
    private JButton closeButton; // Bouton pour fermer le panneau

    public FactoryPanel(Factory factory, Player player) {
        this.factory = factory;
        this.player = player;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.LIGHT_GRAY);

        // Panneau en-tête
        JPanel headerPanel = createHeaderPanel("Gestion de la Factory");
        add(headerPanel, BorderLayout.NORTH);

        // Panneau principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        capacityLabel = new JLabel("Capacité : 0 / " + factory.getFactoryInventory().getQuantityMax(), SwingConstants.CENTER);
        capacityLabel.setFont(new Font("Arial", Font.BOLD, 14));
        capacityLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(capacityLabel);

        // Section pour l'inventaire interne de la Factory
        inventorySection = createInventorySection();
        JScrollPane inventoryScrollPane = new JScrollPane(inventorySection);
        inventoryScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        inventoryScrollPane.setBorder(BorderFactory.createTitledBorder("Inventaire interne de la Factory"));
        inventoryScrollPane.setPreferredSize(new Dimension(600, 150));
        mainPanel.add(inventoryScrollPane);

        // Section pour afficher les recettes disponibles
        recipeSection = createRecipeSection();
        JScrollPane recipeScrollPane = new JScrollPane(recipeSection);
        recipeScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        recipeScrollPane.setBorder(BorderFactory.createTitledBorder("Recettes disponibles"));
        recipeScrollPane.setPreferredSize(new Dimension(600, 200));
        mainPanel.add(recipeScrollPane);

        // Section pour afficher l'inventaire du joueur
        playerInventorySection = createPlayerInventorySection();
        JScrollPane playerInventoryScrollPane = new JScrollPane(playerInventorySection);
        playerInventoryScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        playerInventoryScrollPane.setBorder(BorderFactory.createTitledBorder("Inventaire du joueur"));
        playerInventoryScrollPane.setPreferredSize(new Dimension(600, 150));
        mainPanel.add(playerInventoryScrollPane);

        // Statut du crafting
        craftingStatusLabel = new JLabel("Statut : En attente", SwingConstants.CENTER);
        craftingStatusLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        craftingStatusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(craftingStatusLabel);

        // Bouton pour fermer le panneau
        closeButton = new JButton("Fermer");
        closeButton.addActionListener(e -> this.setVisible(false));
        mainPanel.add(closeButton);

        add(mainPanel, BorderLayout.CENTER);

        updateInventory(); // Initialise l'inventaire de la Factory
        updatePlayerInventory(); // Initialise l'inventaire du joueur
        updateRecipes(); // Initialise les recettes disponibles
    }

    private JPanel createHeaderPanel(String title) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        return headerPanel;
    }

    private JPanel createInventorySection() {
        JPanel inventoryPanel = new JPanel(new GridLayout(0, 4, 10, 10));
        inventoryPanel.setBackground(Color.WHITE);
        return inventoryPanel;
    }

    private JPanel createPlayerInventorySection() {
        JPanel inventoryPanel = new JPanel(new GridLayout(0, 4, 10, 10));
        inventoryPanel.setBackground(Color.WHITE);
        return inventoryPanel;
    }

    private JPanel createRecipeSection() {
        JPanel recipePanel = new JPanel(new GridLayout(0, 3, 10, 10));
        recipePanel.setBackground(Color.WHITE);
        return recipePanel;
    }

    private ImageIcon resizeImageIcon(Image image, int width, int height) {
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }

    public void updateInventory() {
        inventorySection.removeAll();
        for (Recuperable resource : factory.getFactoryInventory().getInventory()) {
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
            JLabel quantityLabel = new JLabel(String.valueOf(resource.getQuantity()), SwingConstants.CENTER);
            JLabel imageLabel = new JLabel(resizeImageIcon((resource.getImage()), 60, 60));

            JButton transferToPlayerButton = new JButton("Vers joueur");
            transferToPlayerButton.addActionListener(e -> {
                factory.FromInventoryToPlayerInventory(resource);
                updateInventory(); // Rafraîchit l'affichage
                updatePlayerInventory(); // Rafraîchit l'inventaire du joueur
                updateCapacityLabel();
            });

            inventorySection.add(nameLabel);
            inventorySection.add(quantityLabel);
            inventorySection.add(imageLabel);
            inventorySection.add(transferToPlayerButton);
        }
        inventorySection.revalidate();
        inventorySection.repaint();
        updateCapacityLabel();
    }

    public void updatePlayerInventory() {
        playerInventorySection.removeAll();
        for (Recuperable resource : player.getInventory()) {
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
            JLabel quantityLabel = new JLabel(String.valueOf(resource.getQuantity()), SwingConstants.CENTER);
            JLabel imageLabel = new JLabel(resizeImageIcon((resource.getImage()), 60, 60));

            JButton transferToFactoryButton = new JButton("Vers Factory");
            transferToFactoryButton.addActionListener(e -> {
                factory.FromPlayerInventoryToInventory(resource);
                updateInventory(); // Rafraîchit l'affichage
                updatePlayerInventory(); // Rafraîchit l'inventaire du joueur
                updateCapacityLabel();
            });

            playerInventorySection.add(nameLabel);
            playerInventorySection.add(quantityLabel);
            playerInventorySection.add(imageLabel);
            playerInventorySection.add(transferToFactoryButton);
        }
        playerInventorySection.revalidate();
        playerInventorySection.repaint();
    }

    public void updateCapacityLabel() {
        int currentQuantity = factory.getFactoryInventory().currentTotalQuantity();
        int maxCapacity = factory.getFactoryInventory().getQuantityMax();
        capacityLabel.setText("Capacité : " + currentQuantity + " / " + maxCapacity);
        capacityLabel.repaint();
    }

    public void updateRecipes() {
        recipeSection.removeAll();
        List<Recette> recipes = RecipeManager.getAllRecipes();

        for (Recette recette : recipes) {
            JLabel recipeNameLabel = new JLabel("<html><b>" + recette.getResultName() + "</b></html>", SwingConstants.CENTER);
            JLabel ingredientsLabel = new JLabel(formatIngredients(recette), SwingConstants.LEFT);
            JButton craftButton = new JButton("Fabriquer (" + recette.getCraftingTime() + " ms)");

            craftButton.addActionListener(e -> {
                if (factory.isCrafting()) {
                    JOptionPane.showMessageDialog(this, "Un crafting est déjà en cours !");
                } else {
                    factory.configure(recette); // Configurer la recette
                    factory.startCrafting(); // Lancer le crafting
                    updateCraftingStatus("Crafting de " + recette.getResultName() + " en cours...");
                    monitorCraftingStatus(); // Lancer la surveillance du crafting
                }
            });

            recipeSection.add(recipeNameLabel);
            recipeSection.add(ingredientsLabel);
            recipeSection.add(craftButton);
        }

        recipeSection.revalidate();
        recipeSection.repaint();
    }

    private void monitorCraftingStatus() {
        new Thread(() -> {
            while (factory.isCrafting()) {
                SwingUtilities.invokeLater(() -> updateCraftingStatus("Crafting en cours..."));
                try {
                    Thread.sleep(500); // Mise à jour régulière
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            SwingUtilities.invokeLater(() -> {
                updateCraftingStatus("Crafting terminé.");
                updateInventory(); // Rafraîchit l'inventaire à la fin
            });
        }).start();
    }

    private String formatIngredients(Recette recette) {
        StringBuilder sb = new StringBuilder("<html>Ingrédients requis :<br>");
        for (Map.Entry<String, Integer> entry : recette.getIngredients().entrySet()) {
            sb.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("<br>");
        }
        sb.append("</html>");
        return sb.toString();
    }

    public void updateCraftingStatus(String status) {
        craftingStatusLabel.setText("Statut : " + status);
        craftingStatusLabel.repaint();
    }
}
