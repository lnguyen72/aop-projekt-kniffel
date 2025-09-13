package model;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final List<Player> players = new ArrayList<Player>();
    private int currentPlayerIndex = 0;
    private final DiceSet diceSet = new DiceSet();
    private final ScoreCalculator calculator = new ScoreCalculator();
    private int rollCount;

    // Spielende-Status
    private boolean gameOver = false;
    private final List<Player> winners = new ArrayList<Player>();
    private int winnerScore = 0;

    /* --------------------------------
       Konstruktoren
    --------------------------------- */

    /** Standard-Konstruktor (z. B. wenn Spieler später hinzugefügt werden). */
    public Game() {
        // Felder sind bereits initialisiert; noch kein Wurf
    }

    /** Komfort-Konstruktor: übernimmt Spieler und macht direkt einen Startwurf. */
    public Game(List<Player> players) {
        if (players == null || players.isEmpty()) {
            throw new IllegalArgumentException("players must not be null or empty");
        }
        this.players.clear();
        this.players.addAll(players);

        currentPlayerIndex = 0;
        rollCount = 0;
        diceSet.resetHolds();
        diceSet.resetValues();   // 0 = leer
        diceSet.rollUnheld();    // Startwurf
        rollCount = 1;
    }

    /* --------------------------------
       Zugriff / Status
    --------------------------------- */

    public void addPlayer(Player player) { players.add(player); }

    public List<Player> getPlayers() { return players; }

    public Player getCurrentPlayer() { return players.get(currentPlayerIndex); }

    public int getCurrentPlayerIndex() { return currentPlayerIndex; }

    public boolean canRoll() { return !gameOver && rollCount < 3; }

    public int[] getDiceValues() { return diceSet.values(); }

    public boolean isDiceHeld(int index) {
        if (index < 0 || index >= diceSet.getAll().length) return false;
        return diceSet.getAll()[index].isHeld();
    }

    public boolean isGameOver() { return gameOver; }

    /** höchste Punktzahl der Gewinner (bei Gleichstand teilen sich mehrere den Sieg) */
    public int getWinnerScore() { return winnerScore; }

    /** defensive Kopie der Gewinnerliste */
    public List<Player> getWinners() { return new ArrayList<Player>(winners); }

    /* --------------------------------
       Aktionen
    --------------------------------- */

    /** Halten/Freigeben toggeln. */
    public void toggleHold(int index) {
        if (gameOver) return;
        if (index < 0 || index >= diceSet.getAll().length) return;
        Dice d = diceSet.getAll()[index];
        d.setHeld(!d.isHeld());
    }

    /** Würfelt alle nicht gehaltenen; erhöht Wurfzähler. */
    public boolean roll() {
        if (!canRoll()) return false;
        diceSet.rollUnheld();
        rollCount = Math.max(1, rollCount + 1);
        return true;
    }

    /** Kategorie buchen – NICHT überschreiben – danach ggf. Spielende prüfen. */
    public void scoreCurrentPlayer(ScoreCategory category) {
        if (gameOver) return;

        // Kategorie nicht doppelt belegen
        ScoreSheet sheet = getCurrentPlayer().getScoreSheet();
        if (sheet.getScore(category) != null) return;

        // nur werten, wenn wirklich 5 Würfel-Ergebnisse da sind
        int[] valsArr = diceSet.values();
        int filled = 0;
        for (int v : valsArr) if (v != 0) filled++;
        if (filled != 5) return;

        List<Integer> vals = new ArrayList<Integer>(5);
        for (int v : valsArr) vals.add(v);

        int points = calculator.calculateScore(category, vals);
        sheet.setScore(category, points);

        // Prüfen, ob jetzt alle Felder aller Spieler belegt sind
        if (checkAndFinalizeIfGameOver()) {
            return; // nichts mehr tun
        }

        // sonst: Nächster Spieler + Auto-Wurf
        nextPlayerAndAutoRoll();
    }

    /** Spiel komplett zurücksetzen und mit Startwurf beginnen. */
    public void reset() {
        gameOver = false;
        winners.clear();
        winnerScore = 0;

        currentPlayerIndex = 0;
        rollCount = 0;
        for (Player p : players) p.getScoreSheet().clear();
        diceSet.resetHolds();
        diceSet.resetValues();
        diceSet.rollUnheld();   // Auto-Wurf zum Start
        rollCount = 1;
    }

    /* --------------------------------
       Internes
    --------------------------------- */

    /** Wechselt zum nächsten Spieler, leert + würfelt automatisch. */
    private void nextPlayerAndAutoRoll() {
        rollCount = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        diceSet.resetHolds();
        diceSet.resetValues();   // => value=0 (clear)
        diceSet.rollUnheld();    // sofort würfeln
        rollCount = 1;
    }

    /** Prüft, ob alle Felder belegt sind; falls ja, setzt gameOver + Gewinnerliste. */
    private boolean checkAndFinalizeIfGameOver() {
        for (Player p : players) {
            ScoreSheet s = p.getScoreSheet();
            for (ScoreCategory c : ScoreCategory.values()) {
                if (s.getScore(c) == null) {
                    return false; // es gibt noch freie Felder
                }
            }
        }

        // Alles voll -> Spielende
        gameOver = true;
        winners.clear();
        winnerScore = Integer.MIN_VALUE;

        for (Player p : players) {
            int total = totalScore(p.getScoreSheet());
            if (total > winnerScore) {
                winnerScore = total;
                winners.clear();
                winners.add(p);
            } else if (total == winnerScore) {
                winners.add(p);
            }
        }
        return true;
    }

    /** Summiert alle gesetzten Scores eines Sheets. */
    private static int totalScore(ScoreSheet sheet) {
        int sum = 0;
        for (ScoreCategory c : ScoreCategory.values()) {
            Integer v = sheet.getScore(c);
            if (v != null) sum += v.intValue();
        }
        return sum;
    }
}
