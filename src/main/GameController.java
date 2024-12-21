package main;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import world.CellType;
import world.Map;


public class GameController {
    private Map gameMap;
    private GameView gameView;

    public GameController(Map gameMap, GameView gameView) {
        this.gameMap = gameMap;
        this.gameView = gameView;

        gameView.setFocusable(true);
        gameView.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
            }
        });
    }

    private void handleKeyPress(int keyCode) {
        int playerX = (int) gameMap.getStartPosition().getX();
        int playerY = (int) gameMap.getStartPosition().getY();

        int newX = playerX;
        int newY = playerY;

        switch (keyCode) {
            case KeyEvent.VK_LEFT -> newX--;
            case KeyEvent.VK_RIGHT -> newX++;
            case KeyEvent.VK_UP -> newY--;
            case KeyEvent.VK_DOWN -> newY++;
        }

        if (gameMap.isAccessible(newX, newY)) {
            gameMap.getCell(playerX, playerY).setType(CellType.EMPTY);
            gameMap.getCell(newX, newY).setType(CellType.PLAYER);
            gameMap.setStartPosition(new java.awt.Point(newX, newY));
            gameView.repaint(); // Demander à la vue de se redessiner
        }
    }
}
