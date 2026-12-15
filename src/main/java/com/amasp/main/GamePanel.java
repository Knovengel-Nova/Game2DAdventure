package com.amasp.main;

import com.amasp.entity.Player;
import com.amasp.objects.SuperObject;
import com.amasp.tile.TileManager;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{
    //SCREEN SETTINGS
    public final int originalTileSize = 16;    //  16x16 tile
    public final int scale = 3;
    public final int tileSize = originalTileSize * scale;  //  48x48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;    //  768px
    public final int screenHeight = tileSize * maxScreenRow;   //  576px

    //WORLD SETTINGS
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;

    // FPS
    int FPS = 100;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;
    TileManager tileM = new TileManager(this);
    public CollisionDetector collisionDetector = new CollisionDetector(this);
    public Player player = new Player(this, keyH);
    public AssetSetter assetSetter = new AssetSetter(this);
    public SuperObject obj[] = new SuperObject[10];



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

    public void setupGame(){
        assetSetter.setObject();
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run(){

        double drawInterval = 1000000000 / FPS; //  0.01666s
        double nextDrawTime = System.nanoTime() + drawInterval;

        while(gameThread != null){

            //  1. UPDATE: update info such as character positions
            update();

            //  2. DRAW: draw the screen with the updated info
            repaint();

            try{
                double remainingTime = nextDrawTime - System.nanoTime();    //  in nanosecs
                remainingTime /= 1000000;   //  in millisecs

                if(remainingTime < 0){
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }

    public void update(){
        player.update();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        // Tile
        tileM.draw(g2);

        // Objects
        for(int i = 0; i < obj.length; i++){
            if(obj[i] != null){
                obj[i].draw(g2, this);
            }
        }

        // PLayer
        player.draw(g2);
        g2.dispose();
    }



}
