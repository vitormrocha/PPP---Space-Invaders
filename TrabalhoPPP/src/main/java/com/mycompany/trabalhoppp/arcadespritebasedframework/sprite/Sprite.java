package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;

public interface Sprite {
    int getX(); 
    int getY(); 
    void setX(int x); 
    void setY(int y);
    Image getImage(); 
    void setImage(Image image);
    boolean isVisible(); 
    void setVisible(boolean visible);
    boolean isDying(); 
    void setDying(boolean dying); 
    void die();
    void act(); 
    Rectangle getRect(); 
    int getImageWidth(); 
    int getImageHeight();
}
