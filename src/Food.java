import javax.swing.*;
import java.awt.*;

public class Food {

    private int x, y;
    private int size = 50;
    private Image image;

    public Food(int x, int y) {
        this.x = x;
        this.y = y;

        // Serum-Bild laden
        image = new ImageIcon("image/serum.png").getImage();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, size, size, null);
    }
}
