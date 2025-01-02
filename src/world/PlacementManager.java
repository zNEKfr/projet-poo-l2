package world;

import entities.*;
import javax.swing.*;
import java.util.Arrays;
import java.util.List;

public class PlacementManager {

    private Map gameMap;

    public PlacementManager(Map gameMap) {
        this.gameMap = gameMap;
    }

    /**
     * Place une machine ou une récolteuse sur la carte.
     * @param machine L'objet à placer (Machine ou Harvester).
     * @param x La position X sur la carte.
     * @param y La position Y sur la carte.
     * @return true si le placement est réussi, false sinon.
     */
    public boolean placeObject(Object machine, int x, int y) {
        if (!isValidPlacement(machine, x, y)) {
            JOptionPane.showMessageDialog(null, "Placement invalide !");
            return false;
        }

        // Met à jour la cellule
        Cell cell = gameMap.getCell(x, y);
        if (machine instanceof Harvester) {
            cell.setType(CellType.HARVESTER);
            cell.setContent(machine);
        } else if (machine instanceof Machine) {
            cell.setType(CellType.MACHINE);
            cell.setContent(machine);
        } else {
            JOptionPane.showMessageDialog(null, "Type inconnu !");
            return false;
        }

        JOptionPane.showMessageDialog(null, "Placement réussi en (" + x + ", " + y + ") !");
        return true;
    }

    /**
     * Vérifie si une cellule est valide pour le placement selon les règles.
     * @param machine L'objet à placer (Machine ou Harvester).
     * @param x La position X.
     * @param y La position Y.
     * @return true si la cellule est valide pour le placement, false sinon.
     */
    private boolean isValidPlacement(Object machine, int x, int y) {
        if (x < 0 || y < 0 || x >= gameMap.getWidth() || y >= gameMap.getHeight()) {
            return false;
        }

        Cell cell = gameMap.getCell(x, y);
        if (cell.getType() != CellType.EMPTY) {
            return false; // La cellule doit être vide pour le placement
        }

        if (machine instanceof Harvester) {
            return isAdjacentToResource(x, y); // Les Harvesters doivent être adjacents à une ressource
        }

        if (machine instanceof Machine) {
            return true; // Les Machines peuvent être placées sur n'importe quelle case vide
        }

        return false;
    }

    /**
     * Vérifie si une cellule est adjacente à une cellule ressource.
     * @param x La position X.
     * @param y La position Y.
     * @return true si la cellule est adjacente à une ressource, false sinon.
     */
    private boolean isAdjacentToResource(int x, int y) {
        List<CellType> resources = Arrays.asList(CellType.IRON, CellType.WOOD, CellType.COAL, CellType.FIBER);

        // Vérifier les 4 directions adjacentes
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];

            if (nx >= 0 && ny >= 0 && nx < gameMap.getWidth() && ny < gameMap.getHeight()) {
                Cell adjacentCell = gameMap.getCell(nx, ny);
                if (resources.contains(adjacentCell.getType())) {
                    return true;
                }
            }
        }
        return false;
    }

    
}
