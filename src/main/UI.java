package main;

import entity.Entity;
import object.ObjectHeart;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import static java.awt.SystemColor.text;

public class UI {

    GamePanel gamePanel;
    Graphics2D g2d;
    Font purisaB, maruMonica;
    BufferedImage heartFull, heartHalf, heartBlank;
    public boolean messageOn = false;
    ArrayList<String> message = new ArrayList<>();
    ArrayList<Integer> messageCounter = new ArrayList<>();
    public boolean gameFinished = false;
    public String currentDialog = "";
    public int commandNum = 0;
    public int slotCol = 0;
    public int slotRow = 0;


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

    public void addMessage(String text) {

        message.add(text);
        messageCounter.add(0);
    }

    public void draw(Graphics2D g2d) {

        this.g2d = g2d;

        g2d.setFont(purisaB);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.WHITE);

        //  TITLE STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_TITLE) {
            drawTitleScreen();
        }

        //  PLAY STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_PLAY) {
            drawPlayerLife();
            drawMessage();
        }

        //  PAUSE STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_PAUSE) {
            drawPlayerLife();
            drawPauseScreen();
        }

        //  DIALOG STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_DIALOG) {
            drawPlayerLife();
            drawDialogScreen();
        }

        //  CHARACTER STATS STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_CHARACTER_STATS) {
            drawCharacterStatsScreen();
            drawInventory();
        }
    }


    private void drawMessage() {

        int messageX = gamePanel.tileSize;
        int messageY = gamePanel.tileSize * 4;
        g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 24F));

        for (int i = 0; i < message.size(); i++) {

            if (messageCounter.get(i) != null) {
                g2d.setColor(Color.BLACK);
                g2d.drawString(message.get(i), messageX + 2, messageY + 2);
                g2d.setColor(Color.WHITE);
                g2d.drawString(message.get(i), messageX, messageY);

                int counter = messageCounter.get(i) + 1;
                messageCounter.set(i, counter);
                messageY += 30;

                if (messageCounter.get(i) > 180) {
                    message.remove(i);
                    messageCounter.remove(i);
                }
            }
        }
    }

    private void drawInventory() {
        int frameX = gamePanel.tileSize * 9;
        int frameY = gamePanel.tileSize;
        int frameWidth = gamePanel.tileSize * 6;
        int frameHeight = gamePanel.tileSize * 5;

        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        final int slotXStart = frameX + 20;
        final int slotYStart = frameY + 20;
        int slotX = slotXStart;
        int slotY = slotYStart;
        int slotSize = gamePanel.tileSize + 3;

        //  DRAW PLAYER'S ITEMS
        for (int i = 0; i < gamePanel.player.inventory.size(); i++) {

            if (gamePanel.player.inventory.get(i) == gamePanel.player.currentWeapon ||
                    gamePanel.player.inventory.get(i) == gamePanel.player.currentShield) {

                g2d.setColor(new Color(240, 190, 90));
                g2d.fillRoundRect(slotX, slotY, gamePanel.tileSize, gamePanel.tileSize, 10, 10);
            }

            g2d.drawImage(gamePanel.player.inventory.get(i).down1, slotX, slotY, null);

            slotX += slotSize;

            if (i == 4 || i == 9 || i == 14) {
                slotX = slotXStart;
                slotY += slotSize;
            }
        }

        int cursorX = slotXStart + (slotSize * slotCol);
        int cursorY = slotYStart + (slotSize * slotRow);
        int cursorWidth = gamePanel.tileSize;
        int cursorHeight = gamePanel.tileSize;

        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

        //  DESCRIPTION FRAME
        int dFrameX = frameX;
        int dFrameY = frameY + frameHeight;
        int dFrameWidth = frameWidth;
        int dFrameHeight = gamePanel.tileSize * 3;


        //DRAW DESCRIPTION TEXT
        int textX = dFrameX + 20;
        int textY = dFrameY + gamePanel.tileSize;
        g2d.setFont(g2d.getFont().deriveFont(24F));

        int itemIndex = getItemIndexOnSlot();

        if (itemIndex < gamePanel.player.inventory.size()) {

            drawSubWindow(dFrameX, dFrameY, dFrameWidth, dFrameHeight);

            for (String line : gamePanel.player.inventory.get(itemIndex).description.split("\n")) {
                g2d.drawString(line, textX, textY);
                textY += 32;
            }
        }

    }

    public int getItemIndexOnSlot() {
        int itemIndex = slotCol + (slotRow * 5);
        return itemIndex;
    }

    private void drawCharacterStatsScreen() {

        final int frameX = gamePanel.tileSize;
        final int frameY = gamePanel.tileSize;
        final int frameWidth = gamePanel.tileSize * 5;
        final int frameHeight = gamePanel.tileSize * 10;

        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        g2d.setColor(Color.WHITE);
        g2d.setFont(g2d.getFont().deriveFont(32F));

        int textX = frameX + 20;
        int textY = frameY + gamePanel.tileSize;
        final int lineHeight = 32;


        //  TEXT
        g2d.drawString("Level", textX, textY);
        textY += lineHeight;
        g2d.drawString("Life", textX, textY);
        textY += lineHeight;
        g2d.drawString("Strength", textX, textY);
        textY += lineHeight;
        g2d.drawString("Dexterity", textX, textY);
        textY += lineHeight;
        g2d.drawString("Attack", textX, textY);
        textY += lineHeight;
        g2d.drawString("Defense", textX, textY);
        textY += lineHeight;
        g2d.drawString("EXP", textX, textY);
        textY += lineHeight;
        g2d.drawString("Next Level", textX, textY);
        textY += lineHeight;
        g2d.drawString("Coins", textX, textY);
        textY += lineHeight + 20;
        g2d.drawString("Weapon", textX, textY);
        textY += lineHeight + 15;
        g2d.drawString("Shield", textX, textY);
        textY += lineHeight;


        //  VALUES
        int tailX = (frameX + frameWidth) - 30;
        textY = frameY + gamePanel.tileSize;
        String value;

        value = String.valueOf(gamePanel.player.level);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.hp + "/" + gamePanel.player.maxHp);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.strength);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.dexterity);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.attack);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.defense);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.exp);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.nextLevelExp);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        value = String.valueOf(gamePanel.player.coins);
        textX = getXForAlignToRightText(value, tailX);
        g2d.drawString(value, textX, textY);
        textY += lineHeight;

        g2d.drawImage(gamePanel.player.currentWeapon.down1, tailX - gamePanel.tileSize, textY - 14, null);
        textY += gamePanel.tileSize;
        g2d.drawImage(gamePanel.player.currentShield.down1, tailX - gamePanel.tileSize, textY - 14, null);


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

    public int getXForAlignToRightText(String text, int tailX) {
        int length = (int) g2d.getFontMetrics().getStringBounds(text, g2d).getWidth();
        int x = tailX - length;

        return x;
    }
}
