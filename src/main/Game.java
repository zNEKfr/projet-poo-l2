package main;

import javax.swing.*;

import entities.Player;
import world.Map;

public class Game {
    public static void main(String[] args) {
        // Créer une carte
        Map gameMap = new Map(20, 15);
        gameMap.generateMap();
        // Initialisation du joueur



        // Créer une fenêtre pour afficher le jeu
        JFrame frame = new JFrame("Gestion de Ressources");
        GameView view = new GameView(gameMap);

        frame.add(view);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
