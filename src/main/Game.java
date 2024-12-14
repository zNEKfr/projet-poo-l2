package main;

import javax.swing.*;
import world.Map;

public class Game {
    public static void main(String[] args) {
        // Créer le modèle
        Map gameMap = new Map(20, 15);
        gameMap.generateMap();

        // Créer la vue
        GameView gameView = new GameView(gameMap);

        // Créer le contrôleur
        new GameController(gameMap, gameView);

        // Créer la fenêtre
        JFrame frame = new JFrame("Gestion de Ressources");
        frame.add(gameView);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
