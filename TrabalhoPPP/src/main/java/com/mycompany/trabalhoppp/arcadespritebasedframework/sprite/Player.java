package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;
import com.mycompany.trabalhoppp.arcadespritebasedframework.Commons;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.image.ImageObserver;
import javax.swing.ImageIcon;

public class Player extends AbstractSprite {
   private static final String PLAYER_IMAGE = "C:\\Users\\Vitor Martins Rocha\\Documents\\NetBeansProjects\\TrabalhoPPP\\images\\player.png";
    private static final int BORDER_LEFT = 2;
    private static final int BORDER_RIGHT = 358;

    public Player() {
        loadImage(PLAYER_IMAGE);
        resetState();
    }

    private void resetState() {
        setX(Commons.INIT_PLAYER_X);
        setY(Commons.INIT_PLAYER_Y);
        setVisible(true);
        setDying(false);
        dx = 0;
    }

    @Override
    public void act() {
        x += dx;
        if (x <= BORDER_LEFT) {
            x = BORDER_LEFT;
        }
        if (x >= BORDER_RIGHT - 2 * imageWidth) {
            x = BORDER_RIGHT - 2 * imageWidth;
        }
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            dx = -2;
        }
        if (key == KeyEvent.VK_RIGHT) {
            dx = 2;
        }
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
            dx = 0;
        }
    }

    @Override
    public Rectangle getRect() {
        return new Rectangle(x, y, imageWidth, imageHeight);
    }
}
