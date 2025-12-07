import java.awt.*;
import java.util.LinkedList;

public class Snake {
    private LinkedList<BodyPart> bodyParts = new LinkedList<>();

    public void ateApple(BodyPart bodyPart){
        bodyParts.add(bodyPart);
    }

    public void draw(Graphics g, Map map){
        for (BodyPart bodyPart : bodyParts) {
            bodyPart.draw(g, map);
        }
    }

    public void update(boolean up, boolean down, boolean right, boolean left) {
        int dx = 0;
        int dy = 0;

        if (up)    dy = -1;
        if (down)  dy =  1;
        if (right) dx =  1;
        if (left)  dx = -1;

        for (int i = bodyParts.size() - 1; i > 0; i--) {
            bodyParts.get(i).setPosX(bodyParts.get(i - 1).getPosX());
            bodyParts.get(i).setPosY(bodyParts.get(i - 1).getPosY());
        }

        BodyPart head = bodyParts.get(0);
        head.setPosX(head.getPosX() + dx);
        head.setPosY(head.getPosY() + dy);
    }

    public LinkedList<BodyPart> getBodyParts() {
        return bodyParts;
    }
}

class BodyPart{
    private int posX = 14;
    private int posY = 14;

    public void draw(Graphics g, Map map){
        map.bodyPartOnTheMap(this.posX, this.posY);
        g.fillRect(this.posX, this.posY, 30, 30);
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }
}
