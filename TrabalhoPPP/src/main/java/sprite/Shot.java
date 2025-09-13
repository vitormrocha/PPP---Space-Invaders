package sprite;

import com.mycompany.trabalhoppp.arcadespritebasedframework.Commons;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.AbstractBadSprite;
import javax.swing.ImageIcon;

public class Shot extends AbstractBadSprite {
    private static final String SHOT_IMAGE = "C:\\Users\\Vitor Martins Rocha\\Documents\\NetBeansProjects\\TrabalhoPPP\\images\\shot.png";
    private static final int H_SPACE = 6;
    private static final int V_SPACE = 1;
    private static final int SHOT_SPEED = 4;

    public Shot() {
        // Default constructor
    }

    public Shot(int x, int y) {
        initShot(x, y);
    }

    private void initShot(int x, int y) {
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(SHOT_IMAGE));
            setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading shot image");
        }
        
        setX(x + H_SPACE);
        setY(y - V_SPACE);
        setVisible(true);
        setDestroyed(false);
    }

    @Override
    public void act() {
        // Shot moves upward
        if (isVisible() && !isDestroyed()) {
            y -= SHOT_SPEED;
            if (y < 0) {
                die();
            }
        }
    }

    @Override
    public void die() {
        super.die();
        setDestroyed(true);
    }
}
