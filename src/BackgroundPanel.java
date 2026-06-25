import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class BackgroundPanel extends JPanel {

    private Image background;

    public BackgroundPanel(String imagePath) {
        background = new ImageIcon(imagePath).getImage();
        setLayout(new GridBagLayout());
        setOpaque(false);
        setFocusable(false);
        enableEvents(AWTEvent.MOUSE_EVENT_MASK);

    }

    @Override

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    protected void processMouseEvent(MouseEvent e) {
        super.processMouseEvent(e);
        // NICHTS tun → Events gehen an die Buttons durch
    }

}
