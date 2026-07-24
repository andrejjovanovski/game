package object;

import entity.Entity;
import main.GamePanel;

public class ObjectRedPotion extends Entity {

    GamePanel gamePanel;
    int value = 5;

    public ObjectRedPotion(GamePanel gamePanel) {
        super(gamePanel);

        this.gamePanel = gamePanel;

        name = "Red Potion";
        type = TYPE_CONSUMABLE;
        down1 = setup("/objects/potion_red", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIt heals your live by." + value + "!";
    }

    public void use(Entity entity) {
        gamePanel.gameState = gamePanel.GAME_STATE_DIALOG;
        gamePanel.ui.currentDialog = "You drank the " + name + "!\n"
                + "Your life has been recovered by " + value + "!";
        entity.hp += value;
        if (gamePanel.player.hp > gamePanel.player.maxHp) {
            gamePanel.player.hp = gamePanel.player.maxHp;
        }
        gamePanel.playSE(2);
    }
}
