package sprite;

import com.mycompany.trabalhoppp.arcadespritebasedframework.Commons;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.AbstractBadSprite;

import javax.swing.ImageIcon;


public class Bomb extends AbstractBadSprite {
  private static final String BOMB_IMAGE = "C:\\Users\\Vitor Martins Rocha\\Documents\\NetBeansProjects\\TrabalhoPPP\\images\\bomb.png";

    public Bomb(int x, int y) {
        initBomb(x, y);
    }

    private void initBomb(int x, int y) {
        setDestroyed(true);
        this.x = x;
        this.y = y;
        
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(BOMB_IMAGE));
            setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading bomb image");
        }
    }

    @Override
    public void act() {
        // Bomb moves downward
        if (!isDestroyed()) {
            y += 1;
            if (y >= Commons.GROUND - getImageHeight()) {
                setDestroyed(true);
            }
        }
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
        if (destroyed) {
            setVisible(false);
        }
    } 
}
