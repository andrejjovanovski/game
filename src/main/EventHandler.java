package main;

import java.awt.*;

public class EventHandler {

    GamePanel gamePanel;
   EventRect eventRectangle[][];

   int previousEventX, previousEventY;
   boolean canTouchEvent = true;

    public EventHandler(GamePanel gamePanel) {
        this.gamePanel = gamePanel;

        eventRectangle = new EventRect[gamePanel.maxWorldCol][gamePanel.maxWorldRow];

        int col = 0;
        int row = 0;

        while (col < gamePanel.maxWorldCol && row < gamePanel.maxWorldRow) {

            eventRectangle[col][row] = new EventRect();
            eventRectangle[col][row].x = 23;
            eventRectangle[col][row].y = 23;
            eventRectangle[col][row].width = 2;
            eventRectangle[col][row].height = 2;
            eventRectangle[col][row].eventRectDefaultX = eventRectangle[col][row].x;
            eventRectangle[col][row].eventRectDefaultY = eventRectangle[col][row].y;

            col++;
            if (col == gamePanel.maxWorldCol) {
                col = 0;
                row++;
            }
        }

    }

    public void checkEvent() {

        int xDistance = Math.abs(gamePanel.player.worldX - previousEventX);
        int yDistance = Math.abs(gamePanel.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);

        if (distance > gamePanel.tileSize) {
            canTouchEvent = true;
        }

        if (canTouchEvent) {
            if (hit(27, 16, "right")) {damagePit(27, 16, gamePanel.GAME_STATE_DIALOG);}
            if (hit(23, 12, "up")) {healingPool(23, 12, gamePanel.GAME_STATE_DIALOG);}
        }
    }


    public boolean hit(int col, int row, String reqDirection) {

        boolean hit = false;

        gamePanel.player.solidArea.x = gamePanel.player.worldX + gamePanel.player.solidArea.x;
        gamePanel.player.solidArea.y = gamePanel.player.worldY + gamePanel.player.solidArea.y;
        eventRectangle[col][row].x = col * gamePanel.tileSize + eventRectangle[col][row].x;
        eventRectangle[col][row].y = row * gamePanel.tileSize + eventRectangle[col][row].y;

        if (gamePanel.player.solidArea.intersects(eventRectangle[col][row]) && !eventRectangle[col][row].eventDone) {
            if (gamePanel.player.direction.equals(reqDirection) || reqDirection.equals("any")) {
                hit = true;

                previousEventX = gamePanel.player.worldX;
                previousEventY = gamePanel.player.worldY;
            }
        }

        gamePanel.player.solidArea.x = gamePanel.player.solidAreaDefaultX;
        gamePanel.player.solidArea.y = gamePanel.player.solidAreaDefaultY;
        eventRectangle[col][row].x = eventRectangle[col][row].eventRectDefaultX;
        eventRectangle[col][row].y = eventRectangle[col][row].eventRectDefaultY;

        return hit;
    }

    private void damagePit(int col, int row, int gameState) {
        gamePanel.gameState = gameState;
        gamePanel.playSE(6);
        gamePanel.ui.currentDialog = "You fell into a pit!";
        gamePanel.player.hp -= 1;
//        eventRectangle[col][row].eventDone = true;
        canTouchEvent = false;
    }

    public void healingPool(int col, int row, int gameState) {
        if (gamePanel.keyHandler.enterPressed) {
            gamePanel.gameState = gameState;
            gamePanel.player.attackCanceled = true;
            gamePanel.playSE(2);
            gamePanel.ui.currentDialog = "You drink the water.\nYou feel better!";
            gamePanel.player.hp = gamePanel.player.maxHp;
            gamePanel.assetSetter.setMonster();
        }
    }
}

