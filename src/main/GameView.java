package main;

import java.awt.*;
import javax.swing.*;
import world.CellType;
import world.Map;

public class GameView extends JPanel {
    private Map gameMap;
    private int cellSize = 32;

    public GameView(Map gameMap) {
        this.gameMap = gameMap;
        this.setPreferredSize(new Dimension(gameMap.getWidth() * cellSize, gameMap.getHeight() * cellSize));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int x = 0; x < gameMap.getWidth(); x++) {
            for (int y = 0; y < gameMap.getHeight(); y++) {
                CellType type = gameMap.getCell(x, y).getType();
                if (type != null) {
                    switch (type) {
                        case EMPTY -> g.setColor(Color.LIGHT_GRAY);
                        case PLAYER -> g.setColor(Color.BLUE);
                        case RESOURCE -> g.setColor(Color.GREEN);
                        case MARKET -> g.setColor(Color.ORANGE);
                        case MACHINE -> g.setColor(Color.RED);
                    }
                    g.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);
                    g.setColor(Color.BLACK);
                    g.drawRect(x * cellSize, y * cellSize, cellSize, cellSize);
                }
            }
        }
    }
}
