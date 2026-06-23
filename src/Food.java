import java.awt.*;

public class Food {

    private int x, y;
    private int size = 20;

    public Food(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }


    public void draw(Graphics g) {

        g.setColor(Color.ORANGE);
        g.fillOval(x, y, size, size);
    }
}
