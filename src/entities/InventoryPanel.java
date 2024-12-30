package entities;

import java.awt.*;
import javax.swing.*;
import main.Recuperable;
import resources.*;

public class InventoryPanel extends JPanel {
    private Player player;
    private JPanel inventorySection;
    private JPanel craftSection;

    public InventoryPanel(Player player) {
        this.player = player;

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

        inventorySection.revalidate(); // Réorganise les composants
        inventorySection.repaint();    // Redessine le panneau
    }

    /**
     * Met à jour la vue des crafts.
     */
    public void updateCraft() {
        craftSection.removeAll(); // Supprime les anciens composants

        // Exemple : Ajout de données fictives pour les crafts
        for (int i = 1; i <= 3; i++) {
            JLabel nameLabel = new JLabel("Craft " + i, SwingConstants.CENTER);
            JLabel quantityLabel = new JLabel("x" + (i * 10), SwingConstants.CENTER);
            JLabel imageLabel = new JLabel(new ImageIcon(new ImageIcon("path/to/icon.png").getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH)));

            craftSection.add(nameLabel);       // Colonne 1
            craftSection.add(quantityLabel);   // Colonne 2
            craftSection.add(imageLabel);      // Colonne 3
        }

        craftSection.revalidate(); // Réorganise les composants
        craftSection.repaint();    // Redessine le panneau
    }
}
