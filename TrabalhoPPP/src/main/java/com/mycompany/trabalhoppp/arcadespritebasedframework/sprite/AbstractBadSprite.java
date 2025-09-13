package com.mycompany.trabalhoppp.arcadespritebasedframework.sprite;

import java.util.LinkedList;
import java.util.List;

public abstract class AbstractBadSprite extends AbstractSprite implements BadSprite {
    protected boolean destroyed = false;
    protected List<BadSprite> badnesses = new LinkedList<>();
    
    public boolean isDestroyed() { 
        return destroyed; 
    }
    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed; 
    }
    public List<BadSprite> getBadnesses() { 
        return badnesses; 
    }
    public void addBadness(BadSprite badness) {
        badnesses.add(badness); 
    }
}
