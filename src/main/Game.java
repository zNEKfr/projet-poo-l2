package main;

import javax.swing.*;
<<<<<<< src/main/Game.java
=======

import world.Cell;
import world.CellType;
>>>>>>> src/main/Game.java
import world.Map;

public class Game {
    

    public static void main(String[] args) {
        // Créer le modèle
        Map gameMap = new Map(20, 15);


        // Créer la vue
        GameView gameView = new GameView(gameMap);
        long seed = 12345; // Une graine fixe pour générer toujours la même carte
        gameMap.generateMap(seed);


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
