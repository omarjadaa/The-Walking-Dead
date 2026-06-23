import javax.swing.*;
import java.awt.*;

public class Player {

    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private int x, y;
    private int width = 50, height = 50;

    private int lives = 10;
    private int kills = 0;

    private Image image;
    private Direction direction = Direction.RIGHT;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        image = new ImageIcon("image/player.png").getImage();
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;

        if (dx > 0) direction = Direction.RIGHT;
        if (dx < 0) direction = Direction.LEFT;
        if (dy < 0) direction = Direction.UP;
        if (dy > 0) direction = Direction.DOWN;
    }

    public void bitten() {
        lives--;
    }

    public boolean isDead() {
        return lives <= 0;
    }

    public void addKill() {
        kills++;
    }

    public int getKills() {
        return kills;
    }

    public void heal() {
        lives = Math.min(10, lives + 3);
    }

    public int getLives() {
        return lives;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        double rotation = switch (direction) {
            case RIGHT -> 0;
            case LEFT  -> Math.PI;
            case UP    -> -Math.PI / 2;
            case DOWN  -> Math.PI / 2;
        };

        int centerX = x + width / 2;
        int centerY = y + height / 2;

        g2.rotate(rotation, centerX, centerY);
        g2.drawImage(image, x, y, width, height, null);
        g2.rotate(-rotation, centerX, centerY);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
