package com.amasp.main;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{
    //SCREEN SETTINGS
    final int originalTileSize = 16;    //  16x16 tile
    final int scale = 3;
    final int tileSize = originalTileSize * scale;  //  48x48
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;
    final int screenWidth = tileSize * maxScreenCol;    //  768px
    final int screenHeight = tileSize * maxScreenRow;   //  576px

    // FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();

    Thread gameThread;

    //  set player's default positions
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

//    @Override
//    public void run(){
//
//        double drawInterval = 1000000000 / FPS; //  0.01666s
//        double nextDrawTime = System.nanoTime() + drawInterval;
//
//        while(gameThread != null){
//
////            long currentTime = System.nanoTime();   //  1000000000ns = 1s
//
//            //  1. UPDATE: update info such as character positions
//            update();
//
//            //  2. DRAW: draw the screen with the updated info
//            repaint();
//
//            try{
//                double remainingTime = nextDrawTime - System.nanoTime();    //  in nanosecs
//                remainingTime /= 1000000;   //  in millisecs
//
//                if(remainingTime < 0){
//                    remainingTime = 0;
//                }
//
//                Thread.sleep((long) remainingTime);
//
//                nextDrawTime += drawInterval;
//            }catch(InterruptedException e){
//                e.printStackTrace();
//            }
//        }
//    }

//  Corrected GameLoop
//@Override
//    public void run() {
//
//        double drawInterval = 1000000000.0 / FPS;
//        double delta = 0;
//
//        long lastTime = System.nanoTime();
//        long currentTime;
//
//        long timer = 0;
//        int updateCount = 0;
//
//        while (gameThread != null) {
//
//            currentTime = System.nanoTime();
//
//            long elapsedTime = currentTime - lastTime;
//            lastTime = currentTime;
//
//            // Prevent huge catch-up updates after a pause
//            elapsedTime = Math.min(elapsedTime, 250_000_000L);
//
//            delta += elapsedTime / drawInterval;
//            timer += elapsedTime;
//
//            boolean updated = false;
//
//            while (delta >= 1) {
//                update();
//                delta--;
//                updateCount++;
//                updated = true;
//            }
//
//            if (updated) {
//                repaint();
//            }
//
//            if (timer >= 1000000000L) {
//                System.out.println("UPS: " + updateCount);
//                updateCount = 0;
//                timer -= 1000000000L;
//            }
//
//            // Sleep until the next update
//            long remainingTime = (long) (drawInterval - (System.nanoTime() - currentTime));
//
//            if (remainingTime > 0) {
//                java.util.concurrent.locks.LockSupport.parkNanos(remainingTime);
//            }
//        }
//    }


//  delta method / accumulator method
    @Override
    public void run() {

        double drawInterval = 1000000000/FPS;
        double delta =0;
        double lastTime = System.nanoTime();
        long currentTime;

        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime-lastTime)/drawInterval;
            timer += (currentTime-lastTime);
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if(timer >= 1000000000){
                System.out.println("FPS: "+drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update(){
        if(keyH.upPressed){
            playerY -= playerSpeed;
        }if(keyH.downPressed){
            playerY += playerSpeed;
        }if(keyH.leftPressed){
            playerX -= playerSpeed;
        }if(keyH.rightPressed){
            playerX += playerSpeed;
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.white);
        g2.fillRect(playerX, playerY, tileSize, tileSize);
        g2.dispose();
    }



}
