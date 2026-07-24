package main;

import entity.NPC_OldMan;
import monster.MonsterGreenSlime;
import object.*;

public class AssetSetter {

    GamePanel gamePanel;

    public AssetSetter(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    public void setObjects() {
        int i = 0;

        gamePanel.objects[i] = new ObjectKey(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 25;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 19;
        i++;

        gamePanel.objects[i] = new ObjectKey(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 21;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 19;
        i++;

        gamePanel.objects[i] = new ObjectKey(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 26;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 21;
        i++;

        gamePanel.objects[i] = new ObjectAxe(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 33;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 21;
        i++;

        gamePanel.objects[i] = new ObjectBlueShield(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 35;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 21;
        i++;

        gamePanel.objects[i] = new ObjectRedPotion(gamePanel);
        gamePanel.objects[i].worldX = gamePanel.tileSize * 22;
        gamePanel.objects[i].worldY = gamePanel.tileSize * 27;
        i++;

    }

    public void setNPC() {
        gamePanel.npc[0] = new NPC_OldMan(gamePanel);
        gamePanel.npc[0].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[0].worldY = gamePanel.tileSize * 21;
    }

    public void setMonster() {

        int i = 0;


        gamePanel.monster[i] = new MonsterGreenSlime(gamePanel);
        gamePanel.monster[i].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[i].worldY = gamePanel.tileSize * 36;
        i++;

        gamePanel.monster[i] = new MonsterGreenSlime(gamePanel);
        gamePanel.monster[i].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[i].worldY = gamePanel.tileSize * 37;
        i++;

        gamePanel.monster[i] = new MonsterGreenSlime(gamePanel);
        gamePanel.monster[i].worldX = gamePanel.tileSize * 24;
        gamePanel.monster[i].worldY = gamePanel.tileSize * 37;
        i++;

        gamePanel.monster[i] = new MonsterGreenSlime(gamePanel);
        gamePanel.monster[i].worldX = gamePanel.tileSize * 34;
        gamePanel.monster[i].worldY = gamePanel.tileSize * 42;
        i++;

        gamePanel.monster[i] = new MonsterGreenSlime(gamePanel);
        gamePanel.monster[i].worldX = gamePanel.tileSize * 38;
        gamePanel.monster[i].worldY = gamePanel.tileSize * 42;
        i++;


    }
}
