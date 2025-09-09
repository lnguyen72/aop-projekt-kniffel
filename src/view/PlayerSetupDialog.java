package view;

import model.Player;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerSetupDialog {

    public static List<Player> askForPlayers() {
        List<Player> players = new ArrayList<>();

        // Anzahl Spieler abfragen
        String input = JOptionPane.showInputDialog(null,
                "Wie viele Spieler?", "Spieleranzahl",
                JOptionPane.QUESTION_MESSAGE);

        if (input == null) return players; // Abbruch
        int count;
        try {
            count = Integer.parseInt(input);
            if (count < 1) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ungültige Zahl!");
            return askForPlayers();
        }

        // Namen abfragen
        for (int i = 1; i <= count; i++) {
            String name = JOptionPane.showInputDialog(null,
                    "Name für Spieler " + i + ":", "Spielernamen",
                    JOptionPane.QUESTION_MESSAGE);

            if (name == null || name.isBlank()) {
                name = "Spieler" + i; // Fallback
            }
            players.add(new Player(name.trim()));
        }

        return players;
    }
}
