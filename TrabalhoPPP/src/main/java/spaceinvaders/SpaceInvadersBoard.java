package spaceinvaders;

import com.mycompany.trabalhoppp.arcadespritebasedframework.AbstractBoard;
import com.mycompany.trabalhoppp.arcadespritebasedframework.Commons;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.BadSprite;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.Player;
import com.mycompany.trabalhoppp.arcadespritebasedframework.sprite.*;

import java.awt.Graphics;

import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Random;

import javax.swing.ImageIcon;
import sprite.Bomb;
import sprite.BomberSprite;
import sprite.Shot;
import sprite.SpriteFactory;

public class SpaceInvadersBoard extends AbstractBoard {
   private Shot shot;
    private int direction = -1;
    private int deaths = 0;
    private static final String EXPLOSION_IMAGE = "C:\\Users\\Vitor Martins Rocha\\Documents\\NetBeansProjects\\TrabalhoPPP\\images\\explosion.png";
    private Random generator = new Random();

    @Override
    protected void createBadSprites() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                BomberSprite alien = SpriteFactory.createBomber(
                    SpaceInvadersCommons.ALIEN_INIT_X + 18 * j,
                    SpaceInvadersCommons.ALIEN_INIT_Y + 18 * i
                );
                badSprites.add(alien);
            }
        }
    }

    @Override
    protected void createOtherSprites() {
        shot = new Shot();
    }

    @Override
    protected void drawOtherSprites(Graphics g) {
        if (shot.isVisible()) {
            g.drawImage(shot.getImage(), shot.getX(), shot.getY(), this);
        }
    }

    @Override
    protected void processOtherSprites(Player player, KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && inGame && !shot.isVisible()) {
            shot = SpriteFactory.createShot(player.getX(), player.getY());
        }
    }

    @Override
    protected void update() {
        checkGameWinCondition();
        updatePlayers();
        updateShot();
        updateAliens();
        updateBombs();
    }

    private void checkGameWinCondition() {
        if (deaths == SpaceInvadersCommons.NUMBER_OF_ALIENS_TO_DESTROY) {
            inGame = false;
            timer.stop();
            message = "Game won!";
        }
    }

    private void updatePlayers() {
        players.forEach(Player::act);
    }

    private void updateShot() {
        if (shot.isVisible()) {
            handleShotCollision();
            shot.act();
        }
    }

    private void handleShotCollision() {
        int shotX = shot.getX();
        int shotY = shot.getY();

        for (BadSprite alien : badSprites) {
            if (alien.isVisible() && checkCollision(shotX, shotY, alien)) {
                handleAlienHit(alien);
                return;
            }
        }
    }

    private boolean checkCollision(int x, int y, BadSprite alien) {
        return x >= alien.getX() && x <= alien.getX() + SpaceInvadersCommons.ALIEN_WIDTH &&
               y >= alien.getY() && y <= alien.getY() + SpaceInvadersCommons.ALIEN_HEIGHT;
    }

    private void handleAlienHit(BadSprite alien) {
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(EXPLOSION_IMAGE));
            alien.setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading explosion image");
        }
        alien.setDying(true);
        deaths++;
        shot.die();
    }

    private void updateAliens() {
        updateAlienDirection();
        moveAliens();
        checkInvasion();
    }

    private void updateAlienDirection() {
        for (BadSprite alien : badSprites) {
            int x = alien.getX();
            if (x >= Commons.BOARD_WIDTH - Commons.BORDER_RIGHT && direction != -1) {
                changeDirection(-1);
                break;
            }
            if (x <= Commons.BORDER_LEFT && direction != 1) {
                changeDirection(1);
                break;
            }
        }
    }

    private void changeDirection(int newDirection) {
        direction = newDirection;
        badSprites.forEach(alien -> 
            alien.setY(alien.getY() + SpaceInvadersCommons.GO_DOWN));
    }

    private void moveAliens() {
        for (BadSprite alien : badSprites) {
            if (alien instanceof BomberSprite) {
                ((BomberSprite) alien).moveX(direction);
            }
        }
    }

    private void checkInvasion() {
        for (BadSprite alien : badSprites) {
            if (alien.isVisible() && alien.getY() > Commons.GROUND - SpaceInvadersCommons.ALIEN_HEIGHT) {
                inGame = false;
                message = "Invasion!";
                return;
            }
        }
    }

    private void updateBombs() {
        for (BadSprite alien : badSprites) {
            if (alien instanceof BomberSprite) {
                BomberSprite bomber = (BomberSprite) alien;
                if (generator.nextInt(15) == SpaceInvadersCommons.CHANCE && bomber.isVisible()) {
                    Bomb bomb = bomber.getBomb();
                    if (bomb.isDestroyed()) {
                        activateBomb(bomb, bomber);
                    }
                }
                checkBombCollision(bomber);
            }
        }
    }

    private void activateBomb(Bomb bomb, BadSprite alien) {
        bomb.setDestroyed(false);
        bomb.setX(alien.getX());
        bomb.setY(alien.getY());
        bomb.setVisible(true);
    }

    private void checkBombCollision(BomberSprite bomber) {
        Bomb bomb = bomber.getBomb();
        if (!bomb.isDestroyed() && bomb.isVisible()) {
            Player player = players.get(0);
            if (player.isVisible() && checkBombPlayerCollision(bomb, player)) {
                handlePlayerHit(player, bomb);
            }
            bomb.act();
        }
    }

    private boolean checkBombPlayerCollision(Bomb bomb, Player player) {
        return bomb.getX() >= player.getX() && 
               bomb.getX() <= player.getX() + SpaceInvadersCommons.PLAYER_WIDTH &&
               bomb.getY() >= player.getY() && 
               bomb.getY() <= player.getY() + SpaceInvadersCommons.PLAYER_HEIGHT;
    }

    private void handlePlayerHit(Player player, Bomb bomb) {
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource(EXPLOSION_IMAGE));
            player.setImage(ii.getImage());
        } catch (Exception e) {
            System.err.println("Error loading explosion image");
        }
        player.setDying(true);
        bomb.setDestroyed(true);
    }  
}
