import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ControladorPacman extends KeyAdapter {
    private final PacMan pacman1;
    private final PacMan pacman2;

    public ControladorPacman(PacMan pacman1, PacMan pacman2) {
        this.pacman1 = pacman1;
        this.pacman2 = pacman2;

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_LEFT -> pacman1.mover(-1, 0);
            case KeyEvent.VK_RIGHT -> pacman1.mover(1, 0);
            case KeyEvent.VK_UP -> pacman1.mover(0, -1);
            case KeyEvent.VK_DOWN -> pacman1.mover(0, 1);
            case KeyEvent.VK_A -> pacman2.mover(-1, 0);
            case KeyEvent.VK_D -> pacman2.mover(1, 0);
            case KeyEvent.VK_W -> pacman2.mover(0, -1);
            case KeyEvent.VK_S -> pacman2.mover(0, 1);
        }
    }
}
