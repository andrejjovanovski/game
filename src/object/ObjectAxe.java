package object;

import entity.Entity;
import main.GamePanel;

public class ObjectAxe extends Entity {

    public ObjectAxe(GamePanel gamePanel) {
        super(gamePanel);
        name = "Woodcutter's Axe";
        down1 = setup("/objects/axe", gamePanel.tileSize, gamePanel.tileSize);
        type = TYPE_AXE;
        attackValue = 2;
        attackArea.width = 30;
        attackArea.height = 30;
        description = "[" + name + "]\nIt's just a stone axe, but still \ncan chop down some trees";
    }
}
