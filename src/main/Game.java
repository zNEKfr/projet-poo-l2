package main;

import javax.swing.*;

import world.Cell;
import world.CellType;
import world.Map;

public class Game {
    

    public static void main(String[] args) {
        // Créer une carte
        Map gameMap = new Map(20, 15);
        long seed = 12345; // Une graine fixe pour générer toujours la même carte
        gameMap.generateMap(seed);


        // Créer une fenêtre pour afficher le jeu
        JFrame frame = new JFrame("Gestion de Ressources");
        GameView view = new GameView(gameMap);

        frame.add(view);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
    
    
}
