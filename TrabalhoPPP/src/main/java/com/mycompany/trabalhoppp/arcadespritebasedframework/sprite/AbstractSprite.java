package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.ImageObserver;
import javax.swing.ImageIcon;

public abstract class AbstractSprite implements Sprite {
    protected boolean visible = true;
    protected Image image;
    protected boolean dying = false;
    protected int x;
    protected int y;
    protected int imageWidth;
    protected int imageHeight;
    protected int dx = 0;

   
    public void die() {
        this.visible = false;
    }

 
    public boolean isVisible() {
        return this.visible;
    }

    
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

   
    public void setImage(Image image) {
        this.image = image;
        getImageDimensions();
    }

   
    public Image getImage() {
        return this.image;
    }

   
    public void setX(int x) {
        this.x = x;
    }

   
    public void setY(int y) {
        this.y = y;
    }

   
    public int getY() {
        return this.y;
    }

    
    public int getX() {
        return this.x;
    }

    
    public int getImageWidth() {
        return this.imageWidth;
    }

    
    public int getImageHeight() {
        return this.imageHeight;
    }

    
    public Rectangle getRect() {
        return new Rectangle(x, y, imageWidth, imageHeight);
    }

    protected void getImageDimensions() {
        if (image != null) {
            ImageObserver observer = null;
            imageWidth = image.getWidth(null);
            imageHeight = image.getHeight(null);
        }
    }

    @Override
    public void setDying(boolean dying) {
        this.dying = dying;
    }

    @Override
    public boolean isDying() {
        return this.dying;
    }

    public void moveX(int direction) {
        this.x += direction;
    }

    public void moveY(int direction) {
        this.y += direction;
    }

    protected void loadImage(String imagePath) {
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(imagePath));
            setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading image: " + imagePath);
        }
    }

    @Override
    public abstract void act();
}
