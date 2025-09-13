package spaceinvaders;

import com.mycompany.trabalhoppp.arcadespritebasedframework.Mainframe;
import com.mycompany.trabalhoppp.arcadespritebasedframework.AbstractBoard;
import java.awt.EventQueue;

public class SpaceInvadersGame extends Mainframe {
    public SpaceInvadersGame() {
        super("Space Invaders");
    }

    @Override
    protected SpaceInvadersBoard createBoard() {
        return new SpaceInvadersBoard();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new SpaceInvadersGame();
        });
    }
}
