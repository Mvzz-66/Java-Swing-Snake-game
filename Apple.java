import java.awt.*;
import java.util.Random;

public class Apple {
    private int posX;
    private int posY;

    public void appleSpawn(Map map){
        Random rowCell = new Random();
        Random colCell = new Random();

        int row = rowCell.nextInt(0, map.getMapGrid().length);
        int col = colCell.nextInt(0, map.getMapGrid()[0].length);

        map.addApple(row, col);
    }
}
