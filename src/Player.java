import javax.swing.*;
import java.awt.*;

public class Player {



    //  feste und begrenzte Werte definieren
    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private int x, y;
    private int width = 100, height = 100;

    private int lives = 20;
    private int kills = 0;

    // Vier Bilder für jede Richtung definieren
    private Image imgRight;
    private Image imgLeft;
    private Image imgUp;
    private Image imgDown;

    // Das aktuell sichtbare Bild
    private Image currentImage;

    private Direction direction = Direction.RIGHT;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;

        // Bilder laden
        imgRight = new ImageIcon("image/player_right.png").getImage();
        imgLeft  = new ImageIcon("image/player_left.png").getImage();
        imgUp    = new ImageIcon("image/player_up.png").getImage();
        imgDown  = new ImageIcon("image/player_down.png").getImage();

        // Startbild
        currentImage = imgRight;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;

        // Richtung bestimmen + Bild wechseln
        if (dx > 0) {
            direction = Direction.RIGHT;
            currentImage = imgRight;
        }
        if (dx < 0) {
            direction = Direction.LEFT;
            currentImage = imgLeft;
        }
        if (dy < 0) {
            direction = Direction.UP;
            currentImage = imgUp;
        }
        if (dy > 0) {
            direction = Direction.DOWN;
            currentImage = imgDown;
        }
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
        g.drawImage(currentImage, x, y, width, height, null);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
