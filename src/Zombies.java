import javax.swing.*;
import java.awt.*;

public class Zombies {

    private int x, y;
    private int width = 90, height = 90;

    private int hitsToDie;

    private Image imageSmallRight;
    private Image imageSmallLeft;
    private Image imageSmallUp;
    private Image imageSmallDown;

    private Image imageBigRight;
    private Image imageBigLeft;
    private Image imageBigUp;
    private Image imageBigDown;

    private Image currentImage;


    public Zombies(int x, int y, int hitsToDie) {
        this.x = x;
        this.y = y;
        this.hitsToDie = hitsToDie;

        // Bilder laden

        imageSmallRight    = new ImageIcon("image/zombie_small_right.png").getImage();
        imageSmallLeft    = new ImageIcon("image/zombie_small_left.png").getImage();
        imageSmallUp    = new ImageIcon("image/zombie_small_up.png").getImage();
        imageSmallDown    = new ImageIcon("image/zombie_small_down.png").getImage();

        imageBigRight = new ImageIcon("image/zombie_big_right.png").getImage();
        imageBigLeft  = new ImageIcon("image/zombie_big_left.png").getImage();
        imageBigUp    = new ImageIcon("image/zombie_big_up.png").getImage();
        imageBigDown  = new ImageIcon("image/zombie_big_down.png").getImage();


        // Welches Bild?

        currentImage = (hitsToDie == 2) ? imageBigDown : imageSmallDown;


    }

    public void update(Player player) {

        int speed = (hitsToDie == 1) ? 2 : 1;

        Rectangle p = player.getBounds();

        // Bewegung + Richtung

        if (p.x > x) {
            x += speed;
            currentImage = (hitsToDie == 2) ? imageBigRight : imageSmallRight;
        }
        if (p.x < x) {
            x -= speed;
            currentImage = (hitsToDie == 2) ? imageBigLeft : imageSmallLeft;
        }
        if (p.y > y) {
            y += speed;
            currentImage = (hitsToDie == 2) ? imageBigDown : imageSmallDown;
        }
        if (p.y < y) {
            y -= speed;
            currentImage = (hitsToDie == 2) ? imageBigUp : imageSmallUp;
        }
    }



    public void hit() {
        hitsToDie--;
        if (hitsToDie == 1) {
            currentImage = imageSmallDown;
        }
    }



    public boolean isDead() {
        return hitsToDie <= 0;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {
        //g.setColor(hitsToDie == 2 ? Color.RED : Color.GREEN); // groß/klein
        g.drawImage(currentImage, x, y, width, height, null);
        //g.fillRect(x, y, width, height);
    }
}
