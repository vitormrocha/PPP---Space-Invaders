package sprite;
import java.util.LinkedList;
import java.util.List;

import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.AbstractBadSprite;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.BadSprite;
import javax.swing.ImageIcon;

public class BomberSprite extends AbstractBadSprite {
   private static final String ALIEN_IMAGE = "C:\\Users\\Vitor Martins Rocha\\Documents\\NetBeansProjects\\TrabalhoPPP\\images\\alien.png";
    private Bomb bomb;

    private BomberSprite(int x, int y) {
        initBomber(x, y);
    }

    private void initBomber(int x, int y) {
        this.x = x;
        this.y = y;
        
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(ALIEN_IMAGE));
            setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading alien image");
        }
        
        bomb = new Bomb(x, y);
        addBadness(bomb);
    }

    public Bomb getBomb() {
        return bomb;
    }

    @Override
    public List<BadSprite> getBadnesses() {
        return badnesses;
    }

    @Override
    public void act() {
        // Alien movement logic can be added here
    }

    public static class Builder {
        private int x;
        private int y;

        public Builder x(int x) {
            this.x = x;
            return this;
        }

        public Builder y(int y) {
            this.y = y;
            return this;
        }

        public BomberSprite build() {
            if (x < 0 || y < 0) {
                throw new IllegalArgumentException("Coordinates must be positive");
            }
            return new BomberSprite(x, y);
        }
    }

    public void moveX(int direction) {
        x += direction;
    }
}
