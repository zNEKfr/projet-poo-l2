package entities;

import java.awt.*;
import javax.swing.*;
import main.Recuperable;

public class HarvesterPanel extends JPanel {
    private final Harvester harvester;
    private final Player player;
    private final JPanel inventorySection;
    private final JLabel capacityLabel;

    public HarvesterPanel(Harvester harvester, Player player) {
        this.harvester = harvester;
        this.player = player;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.LIGHT_GRAY);

        // En-tête
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Gestion de la Récolteuse", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Section principale
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Capacité de la récolteuse
        capacityLabel = new JLabel("Capacité : 0 / " + harvester.getHarvesterInventory().getQuantityMax(), SwingConstants.CENTER);
        capacityLabel.setFont(new Font("Arial", Font.BOLD, 14));
        capacityLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(capacityLabel);

        // Inventaire de la récolteuse
        inventorySection = new JPanel(new GridLayout(0, 3, 10, 10));
        inventorySection.setBackground(Color.WHITE);
        JScrollPane inventoryScrollPane = new JScrollPane(inventorySection);
        inventoryScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        inventoryScrollPane.setBorder(BorderFactory.createTitledBorder("Inventaire de la Récolteuse"));
        inventoryScrollPane.setPreferredSize(new Dimension(500, 200));
        mainPanel.add(inventoryScrollPane);

        // Bouton pour fermer
        JButton closeButton = new JButton("Fermer");
        closeButton.addActionListener(e -> this.setVisible(false));
        mainPanel.add(closeButton);

        add(mainPanel, BorderLayout.CENTER);

        // Initialiser l'affichage
        updateInventory();
    }

    /**
     * Met à jour l'affichage de l'inventaire de la récolteuse.
     */
    public void updateInventory() {
        inventorySection.removeAll();
        for (Recuperable resource : harvester.getHarvesterInventory().getInventory()) {
            // Nom de la ressource
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 12));

            // Quantité de la ressource
            JLabel quantityLabel = new JLabel("Quantité : " + resource.getQuantity(), SwingConstants.CENTER);
            quantityLabel.setFont(new Font("Arial", Font.PLAIN, 12));

            // Bouton pour récupérer la ressource
            JButton transferToPlayerButton = new JButton("Récupérer");
            transferToPlayerButton.addActionListener(e -> {
                harvester.transferToPlayer(resource); // Transfère la ressource au joueur
                updateInventory(); // Met à jour l'affichage de l'inventaire
                updateCapacityLabel(); // Met à jour la capacité affichée
            });

            // Ajouter les éléments à l'interface
            inventorySection.add(nameLabel);
            inventorySection.add(quantityLabel);
            inventorySection.add(transferToPlayerButton);
        }
        inventorySection.revalidate();
        inventorySection.repaint();
    }

    /**
     * Met à jour l'affichage de la capacité de la récolteuse.
     */
    public void updateCapacityLabel() {
        int currentQuantity = harvester.getHarvesterInventory().currentTotalQuantity();
        int maxCapacity = harvester.getHarvesterInventory().getQuantityMax();
        capacityLabel.setText("Capacité : " + currentQuantity + " / " + maxCapacity);
        capacityLabel.repaint();
    }
}
