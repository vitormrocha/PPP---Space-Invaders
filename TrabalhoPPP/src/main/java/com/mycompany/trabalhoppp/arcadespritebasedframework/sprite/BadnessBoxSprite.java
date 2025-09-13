
package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;

import java.util.LinkedList;
import java.util.List;



public class BadnessBoxSprite extends AbstractBadSprite {
    public BadnessBoxSprite() {
        // Construtor padrão
    }

    @Override
    public void act() {
        // Atualiza todos os bad sprites contidos
        for (BadSprite badSprite : badnesses) {
            if (!badSprite.isDestroyed()) {
                badSprite.act();
            }
        }
    }

    public void add(BadSprite badSprite) {
        addBadness(badSprite);
    }

    @Override
    public List<BadSprite> getBadnesses() {
        return super.getBadnesses();
    }
}
