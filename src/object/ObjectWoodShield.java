package object;

import entity.Entity;
import main.GamePanel;

public class ObjectWoodShield extends Entity {

    public ObjectWoodShield(GamePanel gamePanel) {
        super(gamePanel);

        name = "Wood Shield";
        down1 = setup("/objects/shield_wood", gamePanel.tileSize, gamePanel.tileSize);
        type = TYPE_SHIELD;
        defenseValue = 1;
        description = "[" + name + "]\nMade by wood.";
    }
}
