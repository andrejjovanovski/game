package object;

import entity.Entity;
import main.GamePanel;

public class ObjectKey extends Entity {

    public ObjectKey(GamePanel gamePanel) {
        super(gamePanel);

        name = "Key";
        down1 = setup("/objects/key", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIt opens a door.";
    }
}
