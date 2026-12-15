package com.amasp.entity;

import com.amasp.main.GamePanel;
import com.amasp.main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;

    public final int screenX;
    public final int screenY;
    public int hasKey = 0;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImager();
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 32;
        solidArea.height = 32;
        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 -  (gp.tileSize/2);
    }

    public void getPlayerImager(){
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/up00.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/player/down00.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/player/left00.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/player/right00.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/up01.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/down01.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/left01.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/right01.png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void setDefaultValues(){
        worldX  = 30*gp.tileSize;
        worldY = 45*gp.tileSize;
        speed = 4;
        direction = "down";
    }

    public void update(){

        if(keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed){
            if(keyH.upPressed){
                direction = "up";
            }if(keyH.downPressed){
                direction = "down";
            }if(keyH.leftPressed){
                direction = "left";
            }if(keyH.rightPressed){
                direction = "right";
            }

            //  CHECK TILE COLLISION
            collisionOn = false;
            gp.collisionDetector.checkTile(this);

            // CHECK OBJECT COLLISION
            int objInedex = gp.collisionDetector.checkObject(this, true);
            pickupObject(objInedex);


            //  IF COLLISION IS FALSE THE PLAYER CAN MOVE
            if(!collisionOn){
                switch(direction){
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }

            spriteCounter++;
            if(spriteCounter > 10){
                if(spriteNumber == 1){
                    spriteNumber = 2;
                }else if(spriteNumber == 2){
                    spriteNumber = 1;
                }
                spriteCounter = 0;

            }
        }
    }

    public void pickupObject(int i){
        if(i != 999){
            String name = gp.obj[i].name;

            switch (name){
                case "key":
                    hasKey++;
                    gp.obj[i] = null;
                    System.out.println("Keys: "+hasKey);
                    break;
                case "door":
                    if(hasKey > 0){
                        gp.obj[i] = null;
                        hasKey--;
                    }
                    System.out.println("Keys: "+hasKey);
                    break;

                case "boots":
                    speed+=2;
                    gp.obj[i] = null;
                    System.out.println("Speed: "+speed);
                    break;
            }
        }
    }

    public void draw(Graphics2D g2){
        BufferedImage img = null;

        switch (direction){
            case "up":
                if(spriteNumber == 1){
                    img = up1;
                }else if(spriteNumber == 2){
                    img = up2;
                }
                break;
            case "down":
                if(spriteNumber == 1){
                    img = down1;
                }else if(spriteNumber == 2){
                    img = down2;
                }
                break;
            case "left":
                if(spriteNumber == 1) {
                    img = left1;
                }else if(spriteNumber == 2) {
                    img = left2;
                }
                break;
            case "right":
                if(spriteNumber == 1) {
                    img = right1;
                }else if(spriteNumber == 2) {
                    img = right2;
                }
                break;

            default:
                img = down1;

        }

        g2.drawImage(img, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}
