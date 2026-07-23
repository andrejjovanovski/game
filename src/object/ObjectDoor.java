package object;

import entity.Entity;
import main.GamePanel;


public class ObjectDoor extends Entity {

    public ObjectDoor(GamePanel gamePanel) {
        super(gamePanel);
        name = "Door";
        down1 = setup("/objects/door.png", gamePanel.tileSize, gamePanel.tileSize);

        collision = true;
    }
}
