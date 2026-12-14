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

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
        getPlayerImager();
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
        x  = 100;
        y = 100;
        speed = 4;
        direction = "down";
    }

    public void update(){

        if(keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed){
            if(keyH.upPressed){
                direction = "up";
                y -= speed;
            }if(keyH.downPressed){
                direction = "down";
                y += speed;
            }if(keyH.leftPressed){
                direction = "left";
                x -= speed;
            }if(keyH.rightPressed){
                direction = "right";
                x += speed;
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

        g2.drawImage(img,x,y,gp.tileSize, gp.tileSize,  null);
    }
}
