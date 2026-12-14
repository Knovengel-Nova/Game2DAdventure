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
    Tile[] tiles;
    int mapTileNum[][];

    public TileManager(GamePanel gp) {
        this.gp = gp;
        tiles = new Tile[10];
        mapTileNum = new int[gp.maxScreenCol][gp.maxScreenRow];
        getTileImage();
        loadMap("maps/map00.txt");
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

            for (int row = 0; row < gp.maxScreenRow; row++) {

                String line = br.readLine();

                if (line == null) {
                    throw new IOException("Map file has insufficient rows!");
                }

                String[] numbers = line.trim().split("\\s+");

                if (numbers.length != gp.maxScreenCol) {
                    throw new IOException("Invalid number of columns at row: " + row);
                }

                for (int col = 0; col < gp.maxScreenCol; col++) {
                    mapTileNum[col][row] = Integer.parseInt(numbers[col]);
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
            tiles[1].img = ImageIO.read(getClass().getResource("/tiles/brick_wall.png"));
            tiles[2] = new Tile();
            tiles[2].img = ImageIO.read(getClass().getResource("/tiles/water.png"));


        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2){
       for(int i=0; i< mapTileNum.length;  i++){
           for(int j=0; j<mapTileNum[i].length; j++){
               g2.drawImage(tiles[mapTileNum[i][j]].img, gp.tileSize*i, gp.tileSize*j, gp.tileSize, gp.tileSize, null);
           }
       }
    }
}
