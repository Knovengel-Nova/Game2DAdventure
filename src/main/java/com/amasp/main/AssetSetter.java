package com.amasp.main;

import com.amasp.objects.OBJ_BOOTS;
import com.amasp.objects.OBJ_CHEST;
import com.amasp.objects.OBJ_DOOR;
import com.amasp.objects.OBJ_KEY;

public class AssetSetter {
    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject(){
        gp.obj[0] = new OBJ_KEY();
        gp.obj[0].worldX = 23*gp.tileSize;
        gp.obj[0].worldY = 17*gp.tileSize;

        gp.obj[1] = new OBJ_KEY();
        gp.obj[1].worldX = 23*gp.tileSize;
        gp.obj[1].worldY = 40*gp.tileSize;

        gp.obj[2] = new OBJ_KEY();
        gp.obj[2].worldX = 34*gp.tileSize;
        gp.obj[2].worldY = 30*gp.tileSize;

        gp.obj[3] = new OBJ_DOOR();
        gp.obj[3].worldX = 28*gp.tileSize;
        gp.obj[3].worldY = 32*gp.tileSize;

        gp.obj[4] = new OBJ_CHEST();
        gp.obj[4].worldX = 25*gp.tileSize;
        gp.obj[4].worldY = 25*gp.tileSize;

        gp.obj[5] = new OBJ_CHEST();
        gp.obj[5].worldX = 26*gp.tileSize;
        gp.obj[5].worldY = 25*gp.tileSize;

        gp.obj[6] = new OBJ_BOOTS();
        gp.obj[6].worldX = 27*gp.tileSize;
        gp.obj[6].worldY = 27*gp.tileSize;
    }
}
