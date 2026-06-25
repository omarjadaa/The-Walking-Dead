import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private GamePanel gamePanel;
    private LoginManager loginManager;
    private HighscoreManager highscoreManager;
    private String currentPlayerName;


    public GameFrame() {
        //setTitle("THE WALKING DEAD");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setResizable(false);

        highscoreManager = new HighscoreManager("highscores.txt");
        loginManager = new LoginManager(this);

        showStartMenu();

        setVisible(true);
    }


    // STARTMENÜ


    public void showStartMenu() {

        BackgroundPanel menu = new BackgroundPanel("image/werbung.png");

        //GridBagConstraints = ist ein Einstellungs Objekt für das Layout
        GridBagConstraints gbc = new GridBagConstraints();

        //gbc = Regeln, wie ein Button oder Label im Fenster platziert wird.
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton startBtn = new JButton("START");
        JButton highscoreBtn = new JButton("SCORE");
        JButton exitBtn = new JButton("EXIT");

        startBtn.setFont(new Font("Arial", Font.BOLD, 18));
        highscoreBtn.setFont(new Font("Arial", Font.BOLD, 18));
        exitBtn.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridy = 1; menu.add(startBtn, gbc);
        gbc.gridy = 2; menu.add(highscoreBtn, gbc);
        gbc.gridy = 3; menu.add(exitBtn, gbc);


        startBtn.addActionListener(e -> {
            String name = loginManager.askPlayerName();
            startGame(name);
        });

        highscoreBtn.addActionListener(e ->
                showHighscores());

        exitBtn.addActionListener(e ->
                System.exit(0));


         //Zeig jetzt dieses Panel an.
        setContentPane(menu);

        //Berechne das Layout neu.
        revalidate();

        //Zeichne alles neu. (Buttons sichtbar werden)
        repaint();
    }




    // SPIEL STARTEN

    public void startGame(String playerName) {
        this.currentPlayerName = playerName; // <--- Name merken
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

        BackgroundPanel gameOver = new BackgroundPanel("image/gameover.png");
        gameOver.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel scoreLabel = new JLabel("Score: " + score);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 30));
        scoreLabel.setForeground(Color.WHITE);

        JButton retryBtn = new JButton("AGAIN");
        JButton menuBtn = new JButton("HOME");

        retryBtn.setFont(new Font("Arial", Font.BOLD, 22));
        menuBtn.setFont(new Font("Arial", Font.BOLD, 22));


        retryBtn.addActionListener(e -> startGame(currentPlayerName));

        menuBtn.addActionListener(e -> showStartMenu());

        gbc.gridy = 0;
        gameOver.add(scoreLabel, gbc);

        gbc.gridy = 1;
        gameOver.add(retryBtn, gbc);

        gbc.gridy = 2;
        gameOver.add(menuBtn, gbc);

        setContentPane(gameOver);
        revalidate();
        repaint();
    }


    public LoginManager getLoginManager() {
        return loginManager;
    }
}
