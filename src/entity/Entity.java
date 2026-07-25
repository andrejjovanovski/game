package entity;

import main.GamePanel;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Entity {

    GamePanel gamePanel;
    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    public BufferedImage image, image2, image3;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    String dialogues[] = new String[20];


    //  STATE
    public int worldX, worldY;
    public String direction = "down";
    int dialogueIndex = 0;
    public int spriteNumber = 1;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean collision = false;
    boolean attacking = false;
    public boolean alive = true;
    public boolean dying = false;
    boolean hpBarOn = false;

    //  COUNTER
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;
    public int spriteCounter = 0;
    int dyingCounter = 0;
    int hpBarCounter = 0;

    //  CHARACTER ATTRIBUTES
    public int hp, maxHp;
    public String name;
    public int speed;
    public int level;
    public int exp;
    public int maxMana;
    public int mana;
    public int strength;
    public int attack;
    public int defense;
    public int dexterity;
    public int nextLevelExp;
    public int coins;
    public Entity currentWeapon;
    public Entity currentShield;
    public Projectile projectile;

    //  ITEM ATTRIBUTES
    public int attackValue;
    public int defenseValue;
    public String description = "";
    public int useCost;

    //  TYPE
    public int type;
    public final int TYPE_PLAYER = 0;
    public final int TYPE_NPC = 1;
    public final int TYPE_MONSTER = 2;
    public final int TYPE_SWORD = 3;
    public final int TYPE_AXE = 4;
    public final int TYPE_SHIELD = 5;
    public final int TYPE_CONSUMABLE = 6;


    public Entity(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    public void setAction() {}

    public void use(Entity entity) {}

    public void damageReactions() {}

    public void speak() {

        if (dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        }
        gamePanel.ui.currentDialog = dialogues[dialogueIndex];
        dialogueIndex++;

        switch (gamePanel.player.direction) {
            case "up":
                direction = "down";
                break;
            case "down":
                direction = "down";
                break;
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        }
    }

    public void update() {

        setAction();

        collisionOn = false;
        gamePanel.collisionChecker.checkTile(this);
        gamePanel.collisionChecker.checkObject(this, false);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.npc);
        gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
        boolean contactPlayer = gamePanel.collisionChecker.checkPlayer(this);

        if (this.type == TYPE_MONSTER && contactPlayer) {
            if (!gamePanel.player.invincible) {
                gamePanel.playSE(6);

                int damage = attack - gamePanel.player.defense;
                if (damage < 0) {
                    damage = 0;
                }

                gamePanel.player.hp -= damage;
                gamePanel.player.invincible = true;
            }
        }

        // IF COLLISION IS FALSE, PLAYER CAN MOVE
        if (!collisionOn) {
            switch (direction) {
                case "up": worldY -= speed; break;
                case "down": worldY += speed; break;
                case "left": worldX -= speed; break;
                case "right": worldX += speed; break;
            }
        }

        spriteCounter++;
        if (spriteCounter > 12) {
            if (spriteNumber == 1) {
                spriteNumber = 2;
            } else if (spriteNumber == 2) {
                spriteNumber = 1;
            }
            spriteCounter = 0;
        }

        if (invincible) {
            invincibleCounter++;
            if (invincibleCounter > 40) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public void draw(Graphics2D g2d) {

        BufferedImage image = null;
        int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
        int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

        if (
                worldX + gamePanel.tileSize > gamePanel.player.worldX - gamePanel.player.screenX &&
                        worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX &&
                        worldY + gamePanel.tileSize > gamePanel.player.worldY - gamePanel.player.screenY &&
                        worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY
        ) {

            switch (direction) {
                case "up":
                    if (spriteNumber == 1) {
                        image = up1;
                    }
                    if (spriteNumber == 2) {
                        image = up2;
                    }
                    break;
                case "down":
                    if (spriteNumber == 1) {
                        image = down1;
                    }
                    if (spriteNumber == 2) {
                        image = down2;
                    }
                    break;
                case "left":
                    if (spriteNumber == 1) {
                        image = left1;
                    }
                    if (spriteNumber == 2) {
                        image = left2;
                    }
                    break;
                case "right":
                    if (spriteNumber == 1) {
                        image = right1;
                    }
                    if (spriteNumber == 2) {
                        image = right2;
                    }
                    break;
            }

            //  MONSTER HP BAR
            if (type == 2 && hpBarOn) {

                double oneScale = (double) gamePanel.tileSize / maxHp;
                double hpBarValue = oneScale * hp;

                g2d.setColor(new Color(35, 35, 35));
                g2d.fillRect(screenX - 1, screenY - 16, gamePanel.tileSize+2, 12);

                g2d.setColor(new Color(255, 0, 30));
                g2d.fillRect(screenX, screenY - 15, (int) hpBarValue, 10);

                hpBarCounter++;
                if (hpBarCounter > 600) {
                    hpBarOn = false;
                    hpBarCounter = 0;
                }
            }

            if (invincible) {
                hpBarOn = true;
                changeAlpha(g2d, 0.4f);
            }

            if (dying) {
                dyingAnimation(g2d);
            }

            g2d.drawImage(image, screenX, screenY, gamePanel.tileSize, gamePanel.tileSize, null);

            changeAlpha(g2d, 1f);

        }
    }

    private void dyingAnimation(Graphics2D g2d) {

        dyingCounter++;
        int interval = 5;

        if (dyingCounter <= interval) {changeAlpha(g2d, 0f);}
        if (dyingCounter > interval && dyingCounter <= interval * 2) {changeAlpha(g2d, 1f);}
        if (dyingCounter > interval * 2 && dyingCounter <= interval * 3) {changeAlpha(g2d, 0f);}
        if (dyingCounter > interval * 3 && dyingCounter <= interval * 4) {changeAlpha(g2d, 1f);}
        if (dyingCounter > interval * 4 && dyingCounter <= interval * 5) {changeAlpha(g2d, 0f);}
        if (dyingCounter > interval * 5 && dyingCounter <= interval * 6) {changeAlpha(g2d, 1f);}
        if (dyingCounter > interval * 6 && dyingCounter <= interval * 7) {changeAlpha(g2d, 1f);}
        if (dyingCounter > interval * 7 && dyingCounter <= interval * 8) {changeAlpha(g2d, 1f);}

        if (dyingCounter > interval * 8) {
            alive = false;
        }
    }

    public void changeAlpha(Graphics2D g2d, float alphaValue) {
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
    }

    public BufferedImage setup(String imagePath, int width, int height) {
        UtilityTool ut = new UtilityTool();
        BufferedImage image = null;

        try {

            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = ut.scaleImage(image, width, height);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return image;
    }
}
