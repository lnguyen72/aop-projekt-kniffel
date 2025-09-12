package kniffel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Game;
import model.Player;
import view.GamePresenter;
import view.MainWindow;
import view.ScoreTableModel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            List<Player> players = askPlayers();
            if (players == null || players.size() < 2) {
                System.exit(0);
            }

            Game game = new Game(players);
            ScoreTableModel scoreModel = new ScoreTableModel(players); // ggf. an deinen ctor anpassen
            GamePresenter presenter = new GamePresenter(game);

            new MainWindow(presenter, scoreModel);
        });
    }

    /** Fragt Anzahl und Namen der Spieler ab. */
    private static List<Player> askPlayers() {
        int count = 0;
        while (count < 2 || count > 6) {
            String input = JOptionPane.showInputDialog(
                null,
                "Wie viele Spieler? (2–6)",
                "2"
            );
            if (input == null) return null; // Abbruch
            try {
                count = Integer.parseInt(input.trim());
            } catch (NumberFormatException ignored) {}
            if (count < 2 || count > 6) {
                JOptionPane.showMessageDialog(null, "Bitte eine Zahl zwischen 2 und 6 eingeben.");
            }
        }

        List<Player> players = new ArrayList<Player>(count);
        for (int i = 1; i <= count; i++) {
            String name = null;
            while (name == null || name.trim().isEmpty()) {
                name = JOptionPane.showInputDialog(
                    null,
                    "Name für Spieler " + i + ":",
                    "Spieler " + i
                );
                if (name == null) return null; // Abbruch
                name = name.trim();
            }
            players.add(new Player(name));
        }
        return players;
    }
}
