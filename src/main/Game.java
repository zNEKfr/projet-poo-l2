package main;

import entities.*;
import javax.swing.*;
import world.Map;

public class Game {

    public static void main(String[] args) {
        // Initialisation du modèle
        Map gameMap = new Map(48, 30);
        Player player = new Player("Kenz");

        // Vue principale
        GameView gameView = new GameView(gameMap, player);

        // Génération de la carte
        long seed = 12345;
        gameMap.generateMap(seed);

        // Contrôleur
        new GameController(gameMap, gameView, player);

        // Créer la fenêtre
        JFrame frame = new JFrame("Gestion de Ressources");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(gameView); // Ajouter GameView, qui contient l'inventaire centré
        frame.setVisible(true);
    }
}
