package game;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import javax.swing.JPanel;
import java.awt.Graphics;
/*
 * @author Поляков Никита
 */
public class gamen extends JFrame {

    private static gamen game_game;

    public static void main(String[] args) {
    game_game = new gamen();
    game_game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    game_game.setLocation(200, 50);
    game_game.setSize(900, 600);
    game_game.setResizable(false);
    GameField game_field = new GameField();
    game_game.add(game_field);
    game_game.setVisible(true);
}

    public static void onRepaint(Graphics g) {
        g.fillOval(10, 10, 200, 100);
    }

    public static class GameField extends JPanel{

    @Override
    protected void paintComponent(Graphics g) {
    
         super.paint(g);
            onRepaint(g);
    }
  }
}