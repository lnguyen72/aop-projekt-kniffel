package model;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final List<Player> players = new ArrayList<>();
    private int currentPlayerIndex = 0;
    private DiceSet diceSet = new DiceSet();
    private int rollCount = 0;

    public void addPlayer(Player player) {
        players.add(player);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public DiceSet getDiceSet() {
        return diceSet;
    }

    public int[] getDiceValues() {
        return diceSet.getValues();
    }

    public void rollDice() {
        if (rollCount >= 3) throw new IllegalStateException("Max. 3 Würfe pro Runde!");
        diceSet.rollUnheld();
        rollCount++;
    }

    public void scoreCurrentPlayer(ScoreCategory category) {
        // Prüfen ob bereits gewürfelt wurde
        if (rollCount == 0) {
            throw new IllegalStateException("Du musst erst würfeln bevor du Punkte eintragen kannst!");
        }
        
        Player p = getCurrentPlayer();
        int points = category.calculatePoints(diceSet.getValues());
        p.getScoreSheet().setScore(category, points);

        // Zum nächsten Spieler
        rollCount = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        diceSet.resetHolds();
    }

    public boolean isGameOver() {
        return players.stream()
                .allMatch(p -> p.getScoreSheet().isFull());
    }

    public Player getWinner() {
        return players.stream()
                .max((p1, p2) -> Integer.compare(p1.getTotalScore(), p2.getTotalScore()))
                .orElse(null);
    }

    //  Alles zurücksetzen
    public void reset() {
        currentPlayerIndex = 0;
        rollCount = 0;

        // Alle Spieler-Scores löschen
        for (Player p : players) {
            p.getScoreSheet().clear();
        }

        // Würfel zurücksetzen
        diceSet.resetHolds();
        diceSet.resetValues();
    }

}
