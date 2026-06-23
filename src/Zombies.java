import javax.swing.*;
import java.awt.*;

public class Zombies {

    private int x, y;
    private int width = 50, height = 50;

    private int hitsToDie;

    private Image imageSmall;
    private Image imageBig;
    private Image currentImage;

    public Zombies(int x, int y, int hitsToDie) {
        this.x = x;
        this.y = y;
        this.hitsToDie = hitsToDie;

        // Bilder laden
        imageSmall = new ImageIcon("image/zombie_small.png").getImage();
        imageBig   = new ImageIcon("image/zombie_big.png").getImage();

        // Welches Bild?
        currentImage = (hitsToDie == 2) ? imageBig : imageSmall;
    }

    public void update(Player player) {

        // Geschwindigkeit abhängig vom Zombie-Typ

            int speed = (hitsToDie == 1) ? 2 : 1;
        // kleiner Zombie = 2, großer Zombie = 1

        Rectangle p = player.getBounds();

        if (p.x > x) x += speed;
        if (p.x < x) x -= speed;
        if (p.y > y) y += speed;
        if (p.y < y) y -= speed;
    }

    public void hit() {
        hitsToDie--;
        if (hitsToDie == 1) {
            currentImage = imageSmall; // großer Zombie wird klein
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
