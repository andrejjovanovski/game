package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    GamePanel gamePanel;

    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed;

    public KeyHandler(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }


    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        //  PLAY STATE
        if (gamePanel.gameState == gamePanel.GAME_STATE_PLAY) {

            if (code == KeyEvent.VK_W) {
                upPressed = true;
            }
            if (code == KeyEvent.VK_A) {
                leftPressed = true;
            }
            if (code == KeyEvent.VK_S) {
                downPressed = true;
            }
            if (code == KeyEvent.VK_D) {
                rightPressed = true;
            }
            if (code == KeyEvent.VK_P) {
                gamePanel.gameState = gamePanel.GAME_STATE_PAUSE;
            }
            if (code == KeyEvent.VK_ENTER) {
                enterPressed = true;
            }
        }

        //  PAUSE STATE
        else if (gamePanel.gameState == gamePanel.GAME_STATE_PAUSE) {
            if (code == KeyEvent.VK_P) {
                gamePanel.gameState = gamePanel.GAME_STATE_PLAY;
            }
        }

        //  DIALOG STATE
        else if (gamePanel.gameState == gamePanel.GAME_STATE_DIALOG) {
            if (code == KeyEvent.VK_ENTER) {
                gamePanel.gameState = gamePanel.GAME_STATE_PLAY;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
            upPressed = false;
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = false;
        }
        if (code == KeyEvent.VK_S) {
            downPressed = false;
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = false;
        }
    }
}
