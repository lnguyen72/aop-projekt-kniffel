package kniffel;

import model.Game;
import model.Player;
import view.GamePresenter;
import view.MainWindow;
import view.PlayerSetupDialog;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1️⃣ Neues Game-Objekt
            Game game = new Game();

            // 2️⃣ Spielerabfrage über Dialog
            List<Player> players = PlayerSetupDialog.askForPlayers();
            if (players.isEmpty()) {
                System.exit(0); // Abbruch
            }
            for (Player p : players) {
                game.addPlayer(p);
            }

            // 3️⃣ GUI starten
            MainWindow window = new MainWindow();

            // Tabelle initialisieren
            window.initScoreTable(players);

            // 4️⃣ Presenter erstellen
            new GamePresenter(game, window);

            window.setVisible(true);
        });
    }
}



