package view;

import model.Player;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog fuer die Einrichtung der Spieler.
 * Fragt Anzahl und Namen der Spieler ab.
 */
public class PlayerSetupDialog {

    /**
     * Fragt interaktiv nach der Anzahl und den Namen der Spieler.
     * 
     * @return Liste der erstellten Spieler oder leere Liste bei Abbruch
     * @throws IllegalArgumentException wenn ein Spieler keinen Namen hat
     */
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
            JOptionPane.showMessageDialog(null, "Ungueltige Zahl!");
            return askForPlayers();
        }

        // Namen abfragen
        for (int i = 1; i <= count; i++) {
            String name = JOptionPane.showInputDialog(null,
                    "Name fuer Spieler " + i + ":", "Spielernamen",
                    JOptionPane.QUESTION_MESSAGE);

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Spieler muss einen Namen haben");
            }
            players.add(new Player(name.trim()));
        }

        return players;
    }
}
