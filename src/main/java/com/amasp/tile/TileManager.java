package com.amasp.tile;

import com.amasp.main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {
    GamePanel gp;
    public Tile[] tiles;
    public int mapTileNum[][];

    public TileManager(GamePanel gp) {
        this.gp = gp;
        tiles = new Tile[10];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
        getTileImage();
        loadMap("maps/map01.txt");
    }

    public void loadMap(String mapPath) {
        try {
            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream(mapPath);

            if (is == null) {
                throw new IOException("Map file not found!");
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col=0;
            int row=0;

            while(col<gp.maxWorldCol && row<gp.maxWorldRow) {
                String line = br.readLine();
                while(col < gp.maxWorldCol){
                    String nums[] = line.split(" ");
                    int num = Integer.parseInt(nums[col]);
                    mapTileNum[col][row] = num;
                    col++;
                }

                if(col == gp.maxWorldCol) {
                    row++;
                    col=0;
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getTileImage(){
        try {
            tiles[0] = new Tile();
            tiles[0].img = ImageIO.read(getClass().getResource("/tiles/grass.png"));
            tiles[1] = new Tile();
            tiles[1].img = ImageIO.read(getClass().getResource("/tiles/brick.png"));
            tiles[1].collision = true;
            tiles[2] = new Tile();
            tiles[2].img = ImageIO.read(getClass().getResource("/tiles/water.png"));
            tiles[2].collision = true;
            tiles[3] = new Tile();
            tiles[3].img = ImageIO.read(getClass().getResource("/tiles/dirt.png"));
            tiles[4] = new Tile();
            tiles[4].img = ImageIO.read(getClass().getResource("/tiles/tree.png"));
            tiles[4].collision = true;
            tiles[5] = new Tile();
            tiles[5].img = ImageIO.read(getClass().getResource("/tiles/sand.png"));


        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2){
       int worldCol = 0;
       int worldRow = 0;

       while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){
           int tileNum = mapTileNum[worldCol][worldRow];

           int worldX = worldCol * gp.tileSize;
           int worldY = worldRow * gp.tileSize;
           int screenX = worldX - gp.player.worldX + gp.player.screenX;
           int screenY = worldY - gp.player.worldY + gp.player.screenY;

           if(worldX  + gp.tileSize> gp.player.worldX - gp.player.screenX &&
                   worldX - gp.tileSize <gp.player.worldX + gp.player.screenX &&
                   worldY +gp.tileSize > gp.player.worldY - gp.player.screenY &&
                   worldY - gp.tileSize <gp.player.worldY + gp.player.screenY){
               g2.drawImage(tiles[tileNum].img, screenX, screenY, gp.tileSize, gp.tileSize, null);
           }

           worldCol++;

           if(worldCol == gp.maxWorldCol){
               worldCol = 0;
               worldRow++;
           }
       }
    }
}
