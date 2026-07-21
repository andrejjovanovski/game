package main;

import entity.Entity;
import object.ObjectHeart;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class UI {

    GamePanel gamePanel;
    Graphics2D g2d;
    Font purisaB, maruMonica;
    BufferedImage heartFull, heartHalf, heartBlank;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialog = "";
    public int commandNum = 0;


    public UI(GamePanel gamePanel) {
        this.gamePanel = gamePanel;

        try {
            InputStream is = getClass().getResourceAsStream("/font/Purisa Bold.ttf");
            maruMonica = Font.createFont(Font.TRUETYPE_FONT, is);
            is = getClass().getResourceAsStream("/font/x12y16pxMaruMonica.ttf");
            purisaB = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // CREATE HUD OBJECTS
        Entity heart = new ObjectHeart(gamePanel);
        heartFull = heart.image;
        heartHalf = heart.image2;
        heartBlank = heart.image3;

    }

    public void showMessage(String message) {
        this.message = message;
        messageOn = true;
    }

    public void draw(Graphics2D g2d) {

        this.g2d = g2d;

        g2d.setFont(purisaB);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.WHITE);

        if (gamePanel.gameState == gamePanel.GAME_STATE_TITLE) {
            drawTitleScreen();
        }

        if (gamePanel.gameState == gamePanel.GAME_STATE_PLAY) {
            drawPlayerLife();
        }

        if (gamePanel.gameState == gamePanel.GAME_STATE_PAUSE) {
            drawPlayerLife();

            drawPauseScreen();
        }

        if (gamePanel.gameState == gamePanel.GAME_STATE_DIALOG) {
            drawPlayerLife();
            drawDialogScreen();
        }
    }

    private void drawPlayerLife() {

        int x = gamePanel.tileSize / 2;
        int y = gamePanel.tileSize / 2;
        int i = 0;

        //  DRAW MAX HEARTS
        while (i < gamePanel.player.maxHp / 2) {

            g2d.drawImage(heartBlank, x, y, null);
            i++;
            x += gamePanel.tileSize;

        }

        //  RESET
        x = gamePanel.tileSize / 2;
        y = gamePanel.tileSize / 2;
        i = 0;

        //  DRAW CURRENT HEARTS
        while (i < gamePanel.player.hp) {
            g2d.drawImage(heartHalf, x, y, null);
            i++;
            if (i < gamePanel.player.hp) {
                g2d.drawImage(heartFull, x, y, null);
            }
            i++;
            x += gamePanel.tileSize;
        }

    }

    private void drawTitleScreen() {

        g2d.setColor(new Color(70, 120, 80));
        g2d.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

        g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 96F));
        String text = "Blue Boy Adventure";
        int x = getXForCenteredText(text);
        int y = gamePanel.tileSize * 3;

        g2d.setColor(Color.BLACK);
        g2d.drawString(text, x + 5, y + 5);

        g2d.setColor(Color.WHITE);
        g2d.drawString(text, x, y);

        x = gamePanel.screenWidth / 2 - (gamePanel.tileSize * 2) / 2;
        y += gamePanel.tileSize * 2;

        g2d.drawImage(gamePanel.player.down1, x, y, gamePanel.tileSize * 2, gamePanel.tileSize * 2, null);

        g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 48F));
        text = "NEW GAME";
        x = getXForCenteredText(text);
        y += gamePanel.tileSize * 3.5;
        g2d.drawString(text, x, y);

        if (commandNum == 0) {
            g2d.drawString(">", x - gamePanel.tileSize, y);
        }

        text = "LOAD GAME";
        x = getXForCenteredText(text);
        y += gamePanel.tileSize;
        g2d.drawString(text, x, y);

        if (commandNum == 1) {
            g2d.drawString(">", x - gamePanel.tileSize, y);
        }

        text = "QUIT";
        x = getXForCenteredText(text);
        y += gamePanel.tileSize;
        g2d.drawString(text, x, y);

        if (commandNum == 2) {
            g2d.drawString(">", x - gamePanel.tileSize, y);
        }
    }

    private void drawDialogScreen() {

        int x = gamePanel.tileSize * 2;
        int y = gamePanel.tileSize / 2;
        int width = gamePanel.screenWidth - (gamePanel.tileSize * 4);
        int height = gamePanel.tileSize * 4;

        drawSubWindow(x, y, width, height);


        g2d.setFont(g2d.getFont().deriveFont(Font.PLAIN, 20F));
        x += gamePanel.tileSize;
        y += gamePanel.tileSize;

        for (String line : currentDialog.split("\n")) {
            g2d.drawString(line, x, y);
            y += 40;
        }
    }

    public void drawSubWindow(int x, int y, int width, int height) {

        Color color = new Color(0, 0, 0, 210);
        g2d.setColor(color);
        g2d.fillRoundRect(x, y, width, height, 35, 35);

        color = new Color(255, 255, 255);
        g2d.setColor(color);
        g2d.setStroke(new BasicStroke(5));
        g2d.drawRoundRect(x + 5, y + 5, width - 10, height - 10, 25, 25);
    }

    public void drawPauseScreen() {
        g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 60));
        String text = "GAME PAUSED";
        int x = getXForCenteredText(text);
        int y = gamePanel.screenHeight / 2;

        g2d.drawString(text, x, y);
    }

    public int getXForCenteredText(String text) {
        int length = (int) g2d.getFontMetrics().getStringBounds(text, g2d).getWidth();
        int x = (gamePanel.screenWidth / 2) - (length / 2);

        return x;
    }
}
