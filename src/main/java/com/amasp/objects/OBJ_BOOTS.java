package com.amasp.objects;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJ_BOOTS extends SuperObject {
    public OBJ_BOOTS() {
        name = "boots";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/pink_boots.png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
