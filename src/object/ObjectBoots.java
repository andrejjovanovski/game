package object;

import entity.Entity;
import main.GamePanel;

public class ObjectBoots extends Entity {


    public ObjectBoots(GamePanel gamePanel) {
        super(gamePanel);

        name = "Boots";
        down1 = setup("/objects/boots.png", gamePanel.tileSize, gamePanel.tileSize);
    }
}
