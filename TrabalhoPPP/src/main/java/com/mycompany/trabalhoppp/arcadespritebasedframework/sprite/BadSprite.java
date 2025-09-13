
package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;

import java.util.List;


public interface BadSprite extends Sprite {
    boolean isDestroyed(); 
    void setDestroyed(boolean destroyed);
    List<BadSprite> getBadnesses(); 
    void addBadness(BadSprite badness);
}
