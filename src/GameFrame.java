import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private GamePanel gamePanel;
    private LoginManager loginManager;
    private HighscoreManager highscoreManager;

    public GameFrame() {
        setTitle("THE WALKING DEAD");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        highscoreManager = new HighscoreManager("highscores.txt");
        loginManager = new LoginManager(this);

        showStartMenu();

        setVisible(true);
    }


    // STARTMENÜ

    public void showStartMenu() {
        JPanel menu = new JPanel(new GridBagLayout());
        menu.setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("THE WALKING DEAD");
        title.setFont(new Font("Impact", Font.BOLD, 48));
        title.setForeground(Color.RED);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JButton startBtn = new JButton("START");
        JButton highscoreBtn = new JButton("Highscores");
        JButton exitBtn = new JButton("Exit");

        startBtn.setFont(new Font("Arial", Font.BOLD, 22));
        highscoreBtn.setFont(new Font("Arial", Font.BOLD, 22));
        exitBtn.setFont(new Font("Arial", Font.BOLD, 22));

        startBtn.addActionListener(e -> {
            String name = loginManager.askPlayerName();
            startGame(name);
        });

        highscoreBtn.addActionListener(e -> showHighscores());
        exitBtn.addActionListener(e -> System.exit(0));

        gbc.gridy = 0;
        menu.add(title, gbc);

        gbc.gridy = 1;
        menu.add(startBtn, gbc);

        gbc.gridy = 2;
        menu.add(highscoreBtn, gbc);

        gbc.gridy = 3;
        menu.add(exitBtn, gbc);

        setContentPane(menu);
        revalidate();
        repaint();
    }


    // SPIEL STARTEN

    public void startGame(String playerName) {
        gamePanel = new GamePanel(this, playerName, highscoreManager);
        setContentPane(gamePanel);
        gamePanel.requestFocusInWindow();
        revalidate();
        repaint();
    }


    // HIGHSCORES

    public void showHighscores() {
        String highscoresText = highscoreManager.getHighscoresAsText();
        JOptionPane.showMessageDialog(this, highscoresText,
                "Highscores", JOptionPane.INFORMATION_MESSAGE);
    }


    // GAME OVER MENÜ

    public void showGameOver(String playerName, int score) {
        JPanel gameOver = new JPanel(new GridBagLayout());
        gameOver.setBackground(Color.BLACK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JLabel title = new JLabel("GAME OVER");
        title.setFont(new Font("Impact", Font.BOLD, 60));
        title.setForeground(Color.RED);

        JLabel scoreLabel = new JLabel("Score: " + score);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 30));
        scoreLabel.setForeground(Color.WHITE);

        JButton retryBtn = new JButton("PLAY AGAIN");
        JButton menuBtn = new JButton("BACK TO MENU");

        retryBtn.setFont(new Font("Arial", Font.BOLD, 22));
        menuBtn.setFont(new Font("Arial", Font.BOLD, 22));

        retryBtn.addActionListener(e -> {
            String name = loginManager.askPlayerName();
            startGame(name);
        });

        menuBtn.addActionListener(e -> showStartMenu());

        gbc.gridy = 0;
        gameOver.add(title, gbc);

        gbc.gridy = 1;
        gameOver.add(scoreLabel, gbc);

        gbc.gridy = 2;
        gameOver.add(retryBtn, gbc);

        gbc.gridy = 3;
        gameOver.add(menuBtn, gbc);

        setContentPane(gameOver);
        revalidate();
        repaint();
    }

    public LoginManager getLoginManager() {
        return loginManager;
    }
}
