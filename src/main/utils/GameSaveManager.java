package main.utils;

import entities.Factory;
import entities.MachineFeature;
import entities.Market;
import entities.Player;
import java.awt.Point;
import java.io.*;
import main.Recuperable;
import resources.Coal;
import resources.Fiber;
import resources.Iron;
import resources.Wood;
import world.*;

public class GameSaveManager {

    private static final String SAVE_FILE = "savegame.txt";

    // Initialise le fichier de sauvegarde si nécessaire
    public static void initializeSaveFile() {
        File file = new File(SAVE_FILE);
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("player_position:0,0\n");
                writer.write("player_inventory:\n");
                writer.write("player_money:100\n");
                writer.write("map_state:\n");
                System.out.println("Fichier de sauvegarde créé avec des valeurs par défaut.");
            } catch (IOException e) {
                System.err.println("Erreur lors de la création du fichier de sauvegarde : " + e.getMessage());
            }
        }
    }

    // Sauvegarde le jeu
    public static void saveGame(Player player, Market market, Map map) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE))) {
            // Position du joueur
            writer.write("player_position:" + map.getPositionPlayer().x + "," + map.getPositionPlayer().y);
            writer.newLine();

            // Inventaire du joueur
            writer.write("player_inventory:");
            for (Recuperable resource : player.getInventory()) {
                writer.write(resource.getName() + "=" + resource.getQuantity() + ",");
            }
            writer.newLine();

            // Argent du joueur
            writer.write("player_money:" + player.getMoney());
            writer.newLine();

            // État de la carte
            writer.write("map_state:");
            for (int x = 0; x < map.getWidth(); x++) {
                for (int y = 0; y < map.getHeight(); y++) {
                    Cell cell = map.getCell(x, y);
                    if (cell != null) {
                        writer.write(x + "_" + y + "=" + cell.getType().name());
                        writer.write(";");
                    }
                }
            }
            writer.newLine();

            System.out.println("Partie sauvegardée avec succès !");
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    // Charge le jeu
    public static Map loadGame(Player player, Market market) {
        Map map = new Map(48, 30);
        map.clear(); // Réinitialise toutes les cases à EMPTY

        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length < 2) continue;

                String key = parts[0].trim();
                String value = parts[1].trim();

                switch (key) {
                    case "player_position" -> {
                        String[] pos = value.split(",");
                        map.setStartPosition(new Point(
                            Integer.parseInt(pos[0].trim()), 
                            Integer.parseInt(pos[1].trim()))
                        );
                    }
                    case "player_inventory" -> {
                        if (!value.isEmpty()) {
                            for (String res : value.split(",")) {
                                if (res.contains("=")) {
                                    String[] resData = res.split("=");
                                    String type = resData[0].trim();
                                    int quantity = Integer.parseInt(resData[1].trim());
                                    switch (type.toLowerCase()) {
                                        case "iron" -> player.addInventory(new Iron(quantity));
                                        case "wood" -> player.addInventory(new Wood(quantity));
                                        case "coal" -> player.addInventory(new Coal(quantity));
                                        case "fiber" -> player.addInventory(new Fiber(quantity));
                                    }
                                }
                            }
                        }
                    }
                    case "player_money" -> player.setMoney(Integer.parseInt(value));
                    case "map_state" -> {
                        for (String cellData : value.split(";")) {
                            if (!cellData.contains("=")) continue;
                            String[] cellParts = cellData.split("=");
                            String[] coords = cellParts[0].split("_");
                            int x = Integer.parseInt(coords[0].trim());
                            int y = Integer.parseInt(coords[1].trim());
                            String[] typeAndContent = cellParts[1].split(":");
                            CellType type = CellType.valueOf(typeAndContent[0].trim());
                            
                            // Définit le type de la cellule
                            Cell cell = map.getCell(x, y);
                            cell.setType(type);

                            // Initialise le contenu si présent
                            Recuperable resource = switch (type) {
                                case IRON -> new Iron(0, 20); // Associe une ressource de type Iron
                                case WOOD -> new Wood(0, 20);
                                case COAL -> new Coal(0, 20);
                                case FIBER -> new Fiber(0, 20);
                                case FACTORY->new Factory("Facto",1,player,MachineFeature.FRAGILE);
                                default -> null; // Aucun contenu pour les autres types (e.g., EMPTY)
                            };
                    
                            if (resource != null) {
                                cell.setContent(resource); // Associe la ressource si applicable
                            }
                        }
                }

                }
            }
            System.out.println("Partie chargée avec succès !");
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de la partie : " + e.getMessage());
        }
        return map;
    }
}
