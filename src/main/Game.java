package main;

import entities.*;
import javax.swing.*;
import world.Map;

public class Game {
    

    public static void main(String[] args) {
        // Créer le modèle
        Map gameMap = new Map(20, 15);

        Player player=new Player("Kenz");
        // Créer la vue
        GameView gameView = new GameView(gameMap,player);
        long seed = 12345; // Une graine fixe pour générer toujours la même carte
        gameMap.generateMap(seed);
        
        
        
        // Créer le contrôleur
        new GameController(gameMap, gameView,player);
        
        // Créer la fenêtre
        JFrame frame = new JFrame("Gestion de Ressources");
        frame.add(gameView);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
    
    
}
