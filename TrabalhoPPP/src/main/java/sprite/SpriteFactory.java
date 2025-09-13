/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sprite;

import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.Player;

public class SpriteFactory {
    private SpriteFactory() {
        // Utility class - prevent instantiation
    }

    public static Player createPlayer() {
        return new Player();
    }

    public static BomberSprite createBomber(int x, int y) {
        return new BomberSprite.Builder()
                .x(x)
                .y(y)
                .build();
    }

    public static Shot createShot(int x, int y) {
        return new Shot(x, y);
    }

    public static Bomb createBomb(int x, int y) {
        return new Bomb(x, y);
    }
}
