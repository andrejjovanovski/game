package object;

import entity.Entity;
import main.GamePanel;

public class ObjectNormalSword extends Entity {

    public ObjectNormalSword (GamePanel gamePanel) {
        super(gamePanel);

        name = "Normal Sword";
        down1 = setup("/objects/sword_normal", gamePanel.tileSize, gamePanel.tileSize);
        attackValue = 1;

    }
}
