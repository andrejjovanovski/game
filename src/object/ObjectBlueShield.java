package object;

import entity.Entity;
import main.GamePanel;

public class ObjectBlueShield extends Entity {

    public ObjectBlueShield(GamePanel gamePanel) {
        super(gamePanel);
        name = "Blue Shield";
        down1 = setup("/objects/shield_blue", gamePanel.tileSize, gamePanel.tileSize);
        type = TYPE_SHIELD;
        defenseValue = 2;
        description = "[" + name + "]\nA shiny blue shield.";
    }
}
