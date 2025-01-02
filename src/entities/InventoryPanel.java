package entities;

import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import main.Armes.Recette;
import main.Armes.RecipeManager;
import main.utils.ImageLoader;
import main.GameView;
import main.Recuperable;

public class InventoryPanel extends JPanel {
    private Player player;
    private JPanel inventorySection;
    private JPanel craftSection;
    private GameView gameView;

    public InventoryPanel(Player player, GameView gameView) {
        this.player = player;
        this.gameView=gameView;
        // Définit un BorderLayout pour le panneau principal
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(600, 600));        
        setBackground(Color.GRAY);

        // Panneau en-tête
        JPanel headerPanel = createHeaderPanel("Inventaire & Crafts");
        add(headerPanel, BorderLayout.NORTH); // Ajoute l'en-tête en haut

        // Panneau principal pour empiler les deux sections
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        // Panneau pour l'inventaire avec sa barre de défilement
        inventorySection = createInventorySection();
        JScrollPane inventoryScrollPane = new JScrollPane(inventorySection);
        inventoryScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        inventoryScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        inventoryScrollPane.setBorder(BorderFactory.createTitledBorder("Inventaire"));
        inventoryScrollPane.setPreferredSize(new Dimension(600, 200)); // Taille fixe pour la section inventaire
        contentPanel.add(inventoryScrollPane); // Ajoute la barre de défilement pour l'inventaire

        // Panneau pour les crafts avec sa barre de défilement
        craftSection = createCraftSection();
        JScrollPane craftScrollPane = new JScrollPane(craftSection);
        craftScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        craftScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        craftScrollPane.setBorder(BorderFactory.createTitledBorder("Crafts"));
        craftScrollPane.setPreferredSize(new Dimension(600, 200)); // Taille fixe pour la section crafts
        contentPanel.add(craftScrollPane); // Ajoute la barre de défilement pour les crafts

        // Ajoute le panneau principal au centre
        add(contentPanel, BorderLayout.CENTER);

        updateInventory(); // Initialise l'affichage de l'inventaire
        updateCraft(); // Initialise l'affichage des crafts
    }

    /**
     * Crée le panneau en-tête avec un titre.
     */
    private JPanel createHeaderPanel(String text) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(text, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20)); // Style du titre
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.setPreferredSize(new Dimension(600, 50)); // Hauteur fixée pour le panneau
        return headerPanel;
    }

    /**
     * Crée la section pour l'inventaire.
     */
    private JPanel createInventorySection() {
        JPanel inventoryPanel = new JPanel(new GridLayout(0, 3, 10, 10)); // Grille dynamique
        inventoryPanel.setBackground(Color.LIGHT_GRAY);
        return inventoryPanel;
    }

    /**
     * Crée la section pour les crafts.
     */
    private JPanel createCraftSection() {
        JPanel craftPanel = new JPanel(new GridLayout(0, 3, 10, 10)); // Grille dynamique
        craftPanel.setBackground(Color.LIGHT_GRAY);
        return craftPanel;
    }

    /**
     * Redimensionne une image.
     */
    private ImageIcon resizeImageIcon(Image image, int width, int height) {
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resizedImage);
    }

    /**
     * Met à jour la vue de l'inventaire.
     */
    public void updateInventory() {
        inventorySection.removeAll(); // Supprime les anciens composants

        // Ajouter les données de l'inventaire
        for (Recuperable resource : player.getInventory()) {
            // Colonne 1 : Nom de la ressource
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);

            // Colonne 2 : Quantité
            JLabel quantityLabel = new JLabel(String.valueOf(resource.getQuantity()), SwingConstants.CENTER);

            // Colonne 3 : Image redimensionnée
            ImageIcon icon = resizeImageIcon(resource.getImage(), 60, 60);
            JLabel imageLabel = new JLabel(icon, SwingConstants.CENTER);

            // Ajouter les composants à la grille
            inventorySection.add(nameLabel);       // Colonne 1
            inventorySection.add(quantityLabel);   // Colonne 2
            inventorySection.add(imageLabel);      // Colonne 3
        }
        // Ajouter les machines à l'inventaire
    // Ajouter les machines à l'inventaire
    for (Machine machine : player.getMachines()) {
        System.out.println("Machine trouvée : " + machine.getName());
        JPanel machinePanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Marges autour des composants
    
        // Ajouter le nom de la machine
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        JLabel nameLabel = new JLabel(machine.getName(), SwingConstants.CENTER);
        machinePanel.add(nameLabel, gbc);
    
        // Ajouter la quantité
        gbc.gridx = 1;
        JLabel quantityLabel = new JLabel("1", SwingConstants.CENTER);
        machinePanel.add(quantityLabel, gbc);
    
        // Ajouter l'image
        gbc.gridx = 2;
        ImageIcon icon = resizeImageIcon(ImageLoader.getImage("conveyor"), 60, 60);
        JLabel imageLabel = new JLabel(icon, SwingConstants.CENTER);
        machinePanel.add(imageLabel, gbc);
    
        // Ajouter le bouton "Placer"
        gbc.gridx = 3;
        JButton placeButton = new JButton("Placer");
        placeButton.setPreferredSize(new Dimension(80, 30)); // Taille fixe du bouton
        placeButton.addActionListener(e -> {
            System.out.println("Placer machine : " + machine.getName());
            gameView.displayPlacementInterface(player, machine);
        });
        machinePanel.add(placeButton, gbc);

        inventorySection.add(nameLabel);
        inventorySection.add(quantityLabel);
        inventorySection.add(imageLabel);
        inventorySection.add(placeButton);
    }

    // Ajouter les récolteuses à l'inventaire
    for (Harvester harvester : player.getHarvesters()) {
        System.out.println("Harvester trouvé : " + harvester.getName());
        JPanel harvesterPanel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5); // Marges autour des composants

    // Ajouter le nom de la récolteuse
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.CENTER;
    JLabel nameLabel = new JLabel(harvester.getName(), SwingConstants.CENTER);
    harvesterPanel.add(nameLabel, gbc);

    // Ajouter la quantité (fixée à 1 pour une récolteuse individuelle)
    gbc.gridx = 1;
    JLabel quantityLabel = new JLabel("1", SwingConstants.CENTER);
    harvesterPanel.add(quantityLabel, gbc);

    // Ajouter l'image
    gbc.gridx = 2;
    ImageIcon icon = resizeImageIcon(ImageLoader.getImage("harvester"), 60, 60); // Image de récolteuse
    JLabel imageLabel = new JLabel(icon, SwingConstants.CENTER);
    harvesterPanel.add(imageLabel, gbc);

    // Ajouter le bouton "Placer"
    gbc.gridx = 3;
    JButton placeButton = new JButton("Placer");
    placeButton.setPreferredSize(new Dimension(80, 30)); // Taille fixe du bouton
    placeButton.addActionListener(e -> {
        System.out.println("Placer récolteuse : " + harvester.getName());
        gameView.displayPlacementInterface(player, harvester);
    });
    harvesterPanel.add(placeButton, gbc);

        inventorySection.add(nameLabel);
        inventorySection.add(quantityLabel);
        inventorySection.add(imageLabel);
        inventorySection.add(placeButton);
    }
        inventorySection.revalidate(); // Réorganise les composants
        inventorySection.repaint();    // Redessine le panneau
        updateCraft();
    }

    /**
     * Met à jour la vue des crafts.
     */
    public void updateCraft() {
        craftSection.removeAll(); // Supprime les anciens composants
    
        // Récupère toutes les recettes disponibles
        List<Recette> recipes = RecipeManager.getAllRecipes();
    
        // Utilise le gestionnaire de crafting du joueur
        Inventory.Craft craftManager = player.getCraftManager();
    
        for (Recette recette : recipes) {
            if (craftManager.canCraft(recette)) {
                // Nom de l'objet à crafter
                JLabel nameLabel = new JLabel("<html><b>" + recette.getResultName() + "</b></html>", SwingConstants.CENTER);
                nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
    
                // Liste des ingrédients nécessaires
                JLabel ingredientLabel = new JLabel("<html>" + formatIngredients(recette) + "</html>", SwingConstants.LEFT);
    
                // Bouton de craft
                JButton craftButton = new JButton("Crafter "+ (recette.getCraftingTime() / 1000) + "s");
                craftButton.addActionListener(e -> {
                    if (craftManager.craft(recette)) {
                        JOptionPane.showMessageDialog(this, "Craft réussi : " + recette.getResultName());
                        updateInventory(); // Rafraîchit l'inventaire après crafting
                        updateCraft();     // Rafraîchit la section des crafts
                    } else {
                        JOptionPane.showMessageDialog(this, "Ressources insuffisantes !");
                    }
                });
    
                // Ajouter les composants à la grille
                craftSection.add(nameLabel);        // Nom de l'objet
                craftSection.add(ingredientLabel); // Ingrédients
                craftSection.add(craftButton);     // Bouton
            }
        }
    
        craftSection.revalidate();
        craftSection.repaint();
    }
    
    

    private String formatIngredients(Recette recette) {
        StringBuilder sb = new StringBuilder("<b>Ingrédients :</b><br>");
        for (Map.Entry<String, Integer> entry : recette.getIngredients().entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("<br>");
        }
        return sb.toString();
    }
    
}
