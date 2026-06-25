import javax.swing.*;

public class LoginManager {

    //Das Fenster speichern (Haubtfenster)
    private JFrame parent;

    //merkt sich dieses Fenster für spätere Dialoge.
    public LoginManager(JFrame parent) {
        this.parent = parent;
    }

    public String askPlayerName() {
        String name = null;

        //immer wieder fragen
        while (name == null || name.trim().isEmpty()) {
            name = JOptionPane.showInputDialog(parent, "Bitte Namen eingeben:",
                    "Login", JOptionPane.QUESTION_MESSAGE);

            if (name == null) {            // Abbrechen
                System.exit(0);
            }
            if (name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(parent, "Name darf nicht leer sein!",
                        "Fehler", JOptionPane.ERROR_MESSAGE);
            }
        }
        return name.trim();
    }
}
