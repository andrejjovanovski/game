package object;

import entity.Entity;
import main.GamePanel;

public class ObjectKey extends Entity {

    public ObjectKey(GamePanel gamePanel) {
        super(gamePanel);

        name = "Key";
        down1 = setup("/objects/key.png", gamePanel.tileSize, gamePanel.tileSize);
    }
}
