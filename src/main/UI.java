package main;

import java.awt.*;

public class UI {

    GamePanel gamePanel;
    Graphics2D g2d;
    Font arial_40, arial_60B;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialog = "";


    public UI(GamePanel gamePanel) {
        this.gamePanel = gamePanel;

        arial_40 = new Font("Arial", Font.PLAIN, 35);
        arial_60B = new Font("Arial", Font.BOLD, 60);

    }

    public void showMessage(String message) {
        this.message = message;
        messageOn = true;
    }

    public void draw(Graphics2D g2d) {

        this.g2d = g2d;

        g2d.setFont(arial_40);
        g2d.setColor(Color.WHITE);

        if (gamePanel.gameState == gamePanel.GAME_STATE_PLAY) {
            // do play stuff
        }

        if (gamePanel.gameState == gamePanel.GAME_STATE_PAUSE) {
            drawPauseScreen();
        }

        if (gamePanel.gameState == gamePanel.GAME_STATE_DIALOG) {
            drawDialogScreen();
        }
    }

    private void drawDialogScreen() {

        int x = gamePanel.tileSize*2;
        int y = gamePanel.tileSize/2;
        int width = gamePanel.screenWidth - (gamePanel.tileSize*4);
        int height = gamePanel.tileSize*4;

        drawSubWindow(x, y, width, height);


        g2d.setFont(g2d.getFont().deriveFont(Font.PLAIN, 28F));
        x += gamePanel.tileSize;
        y += gamePanel.tileSize;

        for(String line : currentDialog.split("\n")) {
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
        g2d.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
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
