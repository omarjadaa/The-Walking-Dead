import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighscoreManager {

    private String filePath;
    private List<HighscoreEntry> highscores = new ArrayList<>();

    public HighscoreManager(String filePath) {
        this.filePath = filePath;
        loadHighscores();
    }

    public void addHighscore(String name, int score) {
        highscores.add(new HighscoreEntry(name, score));
        Collections.sort(highscores);
    }

    public void loadHighscores() {
        highscores.clear();
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    try {
                        String name = parts[0];
                        int score = Integer.parseInt(parts[1]);
                        highscores.add(new HighscoreEntry(name, score));
                    } catch (NumberFormatException e) {
                        System.err.println("Ungültiger Score: " + line);
                    }
                }
            }
            Collections.sort(highscores);
        } catch (IOException e) {
            System.err.println("Fehler beim Lesen der Highscore-Datei: " + e.getMessage());
        }
    }

    public void saveHighscores() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (HighscoreEntry entry : highscores) {
                bw.write(entry.getName() + ";" + entry.getScore());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Fehler beim Schreiben der Highscore-Datei: " + e.getMessage());
        }
    }

    public String getHighscoresAsText() {
        StringBuilder sb = new StringBuilder("Highscores:\n\n");
        int rank = 1;
        for (HighscoreEntry e : highscores) {
            sb.append(rank++).append(". ")
                    .append(e.getName()).append(" - ")
                    .append(e.getScore()).append("\n");
        }
        return sb.toString();
    }
}


// Hilfsklasse im selben File oder extra Datei


class HighscoreEntry implements Comparable<HighscoreEntry> {

    private String name;
    private int score;

    public HighscoreEntry(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() { return name; }
    public int getScore() { return score; }

    @Override
    public int compareTo(HighscoreEntry o) {
        return Integer.compare(o.score, this.score); // absteigend
    }
}
