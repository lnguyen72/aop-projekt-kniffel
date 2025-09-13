package kniffel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Dice;
import model.Game;
import model.Player;
import view.GamePresenter;
import view.MainWindow;
import view.ScoreTableModel;

/**
 * Hauptklasse des Kniffel-Spiels.
 * Startet die grafische Benutzeroberflaeche und initialisiert das Spiel.
 */
public class Main {
    
    /**
     * Einstiegspunkt des Programms.
     * Startet das Spiel im Event Dispatch Thread.
     * 
     * @param args Kommandozeilenargumente (werden nicht verwendet)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // === Debug-Modus abfragen ===
            int debugChoice = JOptionPane.showConfirmDialog(
                null,
                "Debug-Modus aktivieren?",
                "Debug-Modus",
                JOptionPane.YES_NO_OPTION
            );
            if (debugChoice == JOptionPane.YES_OPTION) {
                Dice.setDebugMode(true);
            }
            if (Dice.isDebugMode()) {
                JOptionPane.showMessageDialog(null,
                    "Debug-Modus aktiv: Vor jedem Wurf wirst du nach Werten gefragt (z.B. 1,2,3,4,5).");
            }
            // === Spieler abfragen ===
            List<Player> players = askPlayers();
            if (players == null || players.size() < 2) {
                System.exit(0);
            }

            // === Spiel initialisieren ===
            Game game = new Game(players);
            ScoreTableModel scoreModel = new ScoreTableModel(players);
            GamePresenter presenter = new GamePresenter(game);

            new MainWindow(presenter, scoreModel);
        });
    }

    /**
     * Fragt die Anzahl und Namen der Spieler ab.
     * 
     * @return Liste der Spieler oder null bei Abbruch
     */
    private static List<Player> askPlayers() {
        int count = 0;
        while (count < 2 || count > 6) {
            String input = JOptionPane.showInputDialog(
                null,
                "Wie viele Spieler? (2–6)",
                "2"
            );
            if (input == null) return null; // Abbruch durch Benutzer
            try {
                count = Integer.parseInt(input.trim());
            } catch (NumberFormatException ignored) {
                // Ungueltige Eingabe ignorieren und erneut fragen
            }
            if (count < 2 || count > 6) {
                JOptionPane.showMessageDialog(null, "Bitte eine Zahl zwischen 2 und 6 eingeben.");
            }
        }

        // Spielerliste erstellen
        List<Player> players = new ArrayList<Player>(count);
        for (int i = 1; i <= count; i++) {
            String name = null;
            while (name == null || name.trim().isEmpty()) {
                name = JOptionPane.showInputDialog(
                    null,
                    "Name fuer Spieler " + i + ":",
                    "Spieler " + i
                );
                if (name == null) return null; // Abbruch durch Benutzer
                name = name.trim();
            }
            players.add(new Player(name));
        }
        return players;
    }
}