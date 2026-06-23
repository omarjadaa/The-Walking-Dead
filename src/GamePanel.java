import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements KeyListener, MouseListener, ActionListener {

    private GameFrame frame;
    private String playerName;
    private HighscoreManager highscoreManager;

    private Player player;
    private ArrayList<Zombies> zombies;
    private ArrayList<Bullet> bullets;
    private Food food;

    private Timer timer;
    private Random random = new Random();

    private boolean up, down, left, right;
    private int score = 0;

    public GamePanel(GameFrame frame, String playerName, HighscoreManager highscoreManager) {
        this.frame = frame;
        this.playerName = playerName;
        this.highscoreManager = highscoreManager;

        setFocusable(true);
        addKeyListener(this);
        addMouseListener(this);

        player = new Player(400, 300);
        zombies = new ArrayList<>();
        bullets = new ArrayList<>();
        spawnInitialZombies();

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    private void spawnInitialZombies() {
        for (int i = 0; i < 5; i++) {
            spawnZombie();
        }
    }

    private void spawnZombie() {
        int x = random.nextInt(800);
        int y = random.nextInt(600);
        boolean big = random.nextBoolean();
        zombies.add(new Zombies(x, y, big ? 2 : 1));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        player.draw(g);

        for (Zombies z : zombies) {
            z.draw(g);
        }

        for (Bullet b : bullets) {
            b.draw(g);
        }

        if (food != null) {
            food.draw(g);
        }

        g.setColor(Color.WHITE);
        g.drawString("Spieler: " + playerName, 10, 20);
        g.drawString("Score: " + score, 10, 40);
        g.drawString("Leben: " + player.getLives(), 10, 60);
        g.drawString("Kills: " + player.getKills(), 10, 80);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }


    public class Bullet {

        private int x, y;
        private double dx, dy;
        private final int size = 6;
        private final int speed = 30;

        public Bullet(int startX, int startY, int targetX, int targetY) {
            this.x = startX;
            this.y = startY;

            double angle = Math.atan2(targetY - y, targetX - x);
            dx = Math.cos(angle) * speed;
            dy = Math.sin(angle) * speed;
        }

        public void update() {
            x += dx;
            y += dy;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, size, size);
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, size, size);
        }

        public int getX() { return x; }
        public int getY() { return y; }
    }







    private void updateGame() {
        int speed = 3;
        if (up) player.move(0, -speed);
        if (down) player.move(0, speed);
        if (left) player.move(-speed, 0);
        if (right) player.move(speed, 0);

        int zombiesToSpawn = 0;

        Iterator<Zombies> zit = zombies.iterator();
        while (zit.hasNext()) {
            Zombies z = zit.next();
            z.update(player);

            if (z.getBounds().intersects(player.getBounds())) {
                player.bitten();
                zit.remove();
                zombiesToSpawn++;

                if (player.isDead()) {
                    gameOver();
                    return;
                }
            }
        }

        for (int i = 0; i < zombiesToSpawn; i++) {
            spawnZombie();
        }

        // BULLETS UPDATE
        Iterator<Bullet> bit = bullets.iterator();
        while (bit.hasNext()) {
            Bullet b = bit.next();
            b.update();

            boolean bulletRemoved = false;

            Iterator<Zombies> zit2 = zombies.iterator();
            while (zit2.hasNext()) {
                Zombies z = zit2.next();
                if (b.getBounds().intersects(z.getBounds())) {
                    z.hit();
                    bit.remove();
                    bulletRemoved = true;

                    if (z.isDead()) {
                        zit2.remove();
                        score += 10;
                        player.addKill();
                        spawnZombie();

                        if (player.getKills() % 5 == 0) {
                            food = new Food(random.nextInt(800), random.nextInt(600));
                        }
                    }
                    break;
                }
            }

            if (!bulletRemoved) {
                if (b.getX() < 0 || b.getX() > 800 || b.getY() < 0 || b.getY() > 600) {
                    bit.remove();
                }
            }
        }

        if (food != null && food.getBounds().intersects(player.getBounds())) {
            player.heal();
            food = null;
        }
    }

    private void gameOver() {
        timer.stop();

        removeKeyListener(this);
        removeMouseListener(this);
        setFocusable(false);

        highscoreManager.addHighscore(playerName, score);
        highscoreManager.saveHighscores();

        frame.showGameOver(playerName, score);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e)) {

            int startX = player.getX() + player.getWidth() / 2;
            int startY = player.getY() + player.getHeight() / 2;

            bullets.add(new Bullet(startX, startY, e.getX(), e.getY()));
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP -> up = true;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> down = true;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> left = true;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> right = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP -> up = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> down = false;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> left = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> right = false;
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
