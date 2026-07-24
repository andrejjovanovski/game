package object;

import entity.Entity;
import main.GamePanel;

public class ObjectNormalSword extends Entity {

    public ObjectNormalSword (GamePanel gamePanel) {
        super(gamePanel);

        name = "Normal Sword";
        down1 = setup("/objects/sword_normal", gamePanel.tileSize, gamePanel.tileSize);
        type = TYPE_SWORD;
        attackValue = 1;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[" + name + "]\nAn old sword.";

    }
}
