package sprite;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.Sprite;
import java.util.ArrayList;
import java.util.List;


public abstract class SpriteObserver {
    private List<Sprite> observedSprites = new ArrayList<>();

    public void addSprite(Sprite sprite) {
        observedSprites.add(sprite);
    }

    public void removeSprite(Sprite sprite) {
        observedSprites.remove(sprite);
    }

    public void updateSprites() {
        for (Sprite sprite : observedSprites) {
            if (sprite.isVisible()) {
                sprite.act();
            }
        }
    }

    public abstract void checkCollisions();
}
