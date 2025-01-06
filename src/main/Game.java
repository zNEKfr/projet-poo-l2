package main;

import entities.*;
import javax.swing.*;
import main.utils.GameSaveManager;
import world.Map;

public class Game {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Fenêtre de choix initiale
            JFrame choiceFrame = new JFrame("Choix de la Partie");
            choiceFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            choiceFrame.setSize(400, 200);
            choiceFrame.setLayout(new BoxLayout(choiceFrame.getContentPane(), BoxLayout.Y_AXIS));
            
            JLabel title = new JLabel("Bienvenue dans le jeu !");
            title.setAlignmentX(JLabel.CENTER_ALIGNMENT);
            title.setFont(title.getFont().deriveFont(18.0f));
            choiceFrame.add(title);

            JButton loadButton = new JButton("Charger une Partie");
            loadButton.setAlignmentX(JButton.CENTER_ALIGNMENT);

            JButton newGameButton = new JButton("Nouvelle Partie");
            newGameButton.setAlignmentX(JButton.CENTER_ALIGNMENT);

            JButton quitButton = new JButton("Quitter");
            quitButton.setAlignmentX(JButton.CENTER_ALIGNMENT);

            choiceFrame.add(Box.createVerticalStrut(20)); // Espacement
            choiceFrame.add(loadButton);
            choiceFrame.add(Box.createVerticalStrut(10));
            choiceFrame.add(newGameButton);
            choiceFrame.add(Box.createVerticalStrut(10));
            choiceFrame.add(quitButton);
            choiceFrame.setLocationRelativeTo(null);
            choiceFrame.setVisible(true);

            // Listener pour Charger une Partie
            loadButton.addActionListener(e -> {
                choiceFrame.dispose(); // Fermer le choix initial
                Player player = new Player("Kenz");
                Market market = new Market(player);

                GameSaveManager.initializeSaveFile(); // Vérifie et génère le fichier si nécessaire
                Map gameMap = GameSaveManager.loadGame(player, market); // Charge la carte à partir de la sauvegarde
                
                if (gameMap == null) {
                    JOptionPane.showMessageDialog(null, "Erreur lors du chargement de la sauvegarde.\nUne nouvelle partie sera créée.", 
                                                  "Erreur de chargement", JOptionPane.ERROR_MESSAGE);
                    gameMap = new Map(48, 30);
                    gameMap.generateMap(System.currentTimeMillis());
                }

                launchGame(player, market, gameMap); // Lancer le jeu avec les données chargées
            });

            // Listener pour Nouvelle Partie
            newGameButton.addActionListener(e -> {
                choiceFrame.dispose(); // Fermer le choix initial
                Player player = new Player("Kenz");
                Market market = new Market(player);

                long seed = System.currentTimeMillis(); // Utilise un timestamp comme graine
                Map gameMap = new Map(48, 30);
                gameMap.generateMap(seed); // Génère une nouvelle carte

                GameSaveManager.saveGame(player, market, gameMap); // Sauvegarde la nouvelle partie
                launchGame(player, market, gameMap); // Lancer le jeu
            });

            // Listener pour Quitter
            quitButton.addActionListener(e -> System.exit(0));
        });
    }

    private static void launchGame(Player player, Market market, Map gameMap) {
        // Vue principale
        GameView gameView = new GameView(gameMap, player);

        // Contrôleur
        new GameController(gameMap, gameView, player);

        // Créer la fenêtre principale
        JFrame gameFrame = new JFrame("Gestion de Ressources");
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setSize(800, 600);

        // Ajout d'un menu
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Menu");
        
        // Menu "Sauvegarder"
        JMenuItem saveMenuItem = new JMenuItem("Sauvegarder");
        saveMenuItem.addActionListener(e -> {
            GameSaveManager.saveGame(player, market, gameMap);
            JOptionPane.showMessageDialog(gameFrame, "Partie sauvegardée avec succès !");
        });
        gameMenu.add(saveMenuItem);

        // Menu "Quitter"
        JMenuItem quitMenuItem = new JMenuItem("Quitter");
        quitMenuItem.addActionListener(e -> System.exit(0)); // Quitte l'application
        gameMenu.add(quitMenuItem);

        menuBar.add(gameMenu);
        gameFrame.setJMenuBar(menuBar);

        // Ajouter GameView, qui contient l'inventaire centré
        gameFrame.add(gameView);
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);
    }
}
