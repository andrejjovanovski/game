package monster;

import entity.Entity;
import main.GamePanel;

import java.util.Random;


public class MonsterGreenSlime extends Entity {

    GamePanel gamePanel;

    public MonsterGreenSlime(GamePanel gamePanel) {
        super(gamePanel);

        this.gamePanel = gamePanel;

        type = TYPE_MONSTER;
        name="Green Slime";
        speed = 1;
        maxHp = 4;
        hp = maxHp;
        attack = 5;
        defense = 0;
        exp = 2;

        solidArea.x = 3;
        solidArea.y = 18;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }

    public void getImage() {
        up1 = setup("/monsters/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        up1 = setup("/monsters/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/monsters/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/monsters/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/monsters/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/monsters/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/monsters/greenslime_down_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/monsters/greenslime_down_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void setAction() {

        actionLockCounter++;

        if (actionLockCounter == 120) {
            Random random = new Random();
            int i = random.nextInt(100) + 1;

            if (i <= 25) {
                direction = "up";
            }
            if (i > 25 && i <= 50) {
                direction = "down";
            }
            if (i > 50 && i <= 75) {
                direction = "left";
            }
            if (i > 75) {
                direction = "right";
            }

            actionLockCounter = 0;
        }
    }

    public void damageReaction() {

        actionLockCounter = 0;
        direction = gamePanel.player.direction;
    }

}
