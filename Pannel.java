import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Pannel extends JPanel {
    private Map map = new Map();
    private Apple apple = new Apple();
    private Snake snake = new Snake();

    private boolean up, down, left, right = false;

    public Pannel(){
        setLayout(null);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                if (key == KeyEvent.VK_UP)    up = true;
                if (key == KeyEvent.VK_DOWN)  down = true;
                if (key == KeyEvent.VK_LEFT)  left = true;
                if (key == KeyEvent.VK_RIGHT) right = true;
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();
                if (key == KeyEvent.VK_UP)    up = false;
                if (key == KeyEvent.VK_DOWN)  down = false;
                if (key == KeyEvent.VK_LEFT)  left = false;
                if (key == KeyEvent.VK_RIGHT) right = false;
            }
        });
        setFocusable(true);
        requestFocusInWindow();
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int rows = map.getMapGrid().length;
        int cols = map.getMapGrid()[0].length;

        apple.appleSpawn(map);
        snake.ateApple(new BodyPart());

        //Visualizzazione delle celle
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = i * map.getCellSize();
                int y = j * map.getCellSize();
                g.drawRect(x, y, map.getCellSize(), map.getCellSize());
                if(map.getMapGrid()[i][j] == 1){
                    snake.draw(g, map); //disegno il serpente
                }
                if(map.getMapGrid()[i][j] == 2){
                    g.fillRect(x, y, 30, 30); // mela
                }
            }
        }

        map.stampaMap();
    }
}
