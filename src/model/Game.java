package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Hauptklasse des Kniffel-Spiels.
 * Verwaltet Spieler, Wuerfel, Spielablauf und Punkteberechnung.
 */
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

    /**
     * Standard-Konstruktor (z. B. wenn Spieler später hinzugefügt werden).
     * Erstellt ein leeres Spiel ohne Spieler.
     */
    public Game() {
        // Felder sind bereits initialisiert; noch kein Wurf
    }

    /**
     * Komfort-Konstruktor: übernimmt Spieler und macht direkt einen Startwurf.
     * 
     * @param players Liste der Spieler (darf nicht null oder leer sein)
     * @throws IllegalArgumentException wenn die Spielerliste ungueltig ist
     */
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

    /**
     * Fügt einen Spieler zum Spiel hinzu.
     * 
     * @param player Der hinzuzufügende Spieler
     */
    public void addPlayer(Player player) { 
        players.add(player); 
    }

    /**
     * Gibt alle Spieler zurueck.
     * 
     * @return Liste aller Spieler
     */
    public List<Player> getPlayers() { 
        return players; 
    }

    /**
     * Gibt den aktuell aktiven Spieler zurueck.
     * 
     * @return Aktueller Spieler
     */
    public Player getCurrentPlayer() { 
        return players.get(currentPlayerIndex); 
    }

    /**
     * Gibt den Index des aktuellen Spielers zurueck.
     * 
     * @return Index des aktuellen Spielers
     */
    public int getCurrentPlayerIndex() { 
        return currentPlayerIndex; 
    }

    /**
     * Prueft, ob gewuerfelt werden kann.
     * 
     * @return true wenn Spiel nicht beendet und weniger als 3 Wuerfe gemacht
     */
    public boolean canRoll() { 
        return !gameOver && rollCount < 3; 
    }

    /**
     * Gibt die aktuellen Wuerfelwerte zurueck.
     * 
     * @return Array mit den Wuerfelwerten
     */
    public int[] getDiceValues() { 
        return diceSet.values(); 
    }

    /**
     * Prueft, ob ein bestimmter Wuerfel gehalten wird.
     * 
     * @param index Index des Wuerfels (0-4)
     * @return true wenn gehalten, false sonst
     */
    public boolean isDiceHeld(int index) {
        if (index < 0 || index >= diceSet.getAll().length) return false;
        return diceSet.getAll()[index].isHeld();
    }

    /**
     * Prueft, ob das Spiel beendet ist.
     * 
     * @return true wenn beendet, false sonst
     */
    public boolean isGameOver() { 
        return gameOver; 
    }

    /**
     * Gibt die hoechste Punktzahl der Gewinner zurueck.
     * Bei Gleichstand teilen sich mehrere Spieler den Sieg.
     * 
     * @return Hoechste Punktzahl
     */
    public int getWinnerScore() { 
        return winnerScore; 
    }

    /**
     * Gibt eine defensive Kopie der Gewinnerliste zurueck.
     * 
     * @return Liste der Gewinner
     */
    public List<Player> getWinners() { 
        return new ArrayList<Player>(winners); 
    }

    /* --------------------------------
       Aktionen
    --------------------------------- */

    /**
     * Schaltet das Halten eines Wuerfels um.
     * 
     * @param index Index des Wuerfels (0-4)
     */
    public void toggleHold(int index) {
        if (gameOver) return;
        if (index < 0 || index >= diceSet.getAll().length) return;
        Dice d = diceSet.getAll()[index];
        d.setHeld(!d.isHeld());
    }

    public boolean roll() {
        if (!canRoll()) return false;
    
        // Debug: Eingabe neuer Werte vor dem Wurf
        if (Dice.isDebugMode()) {
            String input = javax.swing.JOptionPane.showInputDialog(
                null,
                "Debug-Modus aktiv: Gib 5 Würfelwerte ein (z.B. 1,2,3,4,5):",
                "Debug-Wurf",
                javax.swing.JOptionPane.PLAIN_MESSAGE
            );
    
            if (input != null && !input.trim().isEmpty()) {
                String[] parts = input.split(",");
                List<Integer> values = new ArrayList<>();
                for (String p : parts) {
                    try {
                        int v = Integer.parseInt(p.trim());
                        if (v >= 1 && v <= 6) values.add(v);
                    } catch (NumberFormatException ignored) {}
                }
                if (!values.isEmpty()) {
                    Dice.setDebugValues(values);
                }
            }
        }
    
        // Würfel setzen / würfeln
        diceSet.rollUnheld();
        rollCount = Math.max(1, rollCount + 1);
        return true;
    }    

    /**
     * Bucht eine Kategorie fuer den aktuellen Spieler.
     * Ueberschreibt keine bereits gesetzten Kategorien.
     * Prueft nach der Buchung, ob das Spiel beendet ist.
     * 
     * @param category Die zu buchende Kategorie
     */
    public void scoreCurrentPlayer(ScoreCategory category) {
        if (gameOver) return;

        // Kategorie nicht doppelt belegen
        ScoreSheet sheet = getCurrentPlayer().getScoreSheet();
        if (sheet.getScore(category) != null) return;

        // nur werten, wenn wirklich 5 Wuerfel-Ergebnisse da sind
        int[] valsArr = diceSet.values();
        int filled = 0;
        for (int v : valsArr) {
            if (v != 0) filled++;
        }
        if (filled != 5) return;

        List<Integer> vals = new ArrayList<Integer>(5);
        for (int v : valsArr) vals.add(v);

        int points = calculator.calculateScore(category, vals);
        sheet.setScore(category, points);

        // Pruefen, ob jetzt alle Felder aller Spieler belegt sind
        if (checkAndFinalizeIfGameOver()) {
            return; // nichts mehr tun
        }

        // sonst: Naechster Spieler + Auto-Wurf
        nextPlayerAndAutoRoll();
    }

    /**
     * Setzt das Spiel komplett zurueck und beginnt mit einem Startwurf.
     * Alle Punkte werden geloescht und das Spiel startet neu.
     */
    public void reset() {
        gameOver = false;
        winners.clear();
        winnerScore = 0;

        currentPlayerIndex = 0;
        rollCount = 0;
        for (Player p : players) {
            p.getScoreSheet().clear();
        }
        diceSet.resetHolds();
        diceSet.resetValues();
        diceSet.rollUnheld();   // Auto-Wurf zum Start
        rollCount = 1;
    }

    /* --------------------------------
       Internes
    --------------------------------- */

    /**
     * Wechselt zum naechsten Spieler und wuerfelt automatisch.
     * Setzt alle Wuerfel zurueck und macht einen neuen Wurf.
     */
    private void nextPlayerAndAutoRoll() {
        rollCount = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        diceSet.resetHolds();
        diceSet.resetValues();   // => value=0 (clear)
        diceSet.rollUnheld();    // sofort wuerfeln
        rollCount = 1;
    }

    /**
     * Prueft, ob alle Felder belegt sind.
     * Falls ja, wird das Spiel beendet und die Gewinner ermittelt.
     * 
     * @return true wenn Spiel beendet, false sonst
     */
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

    /**
     * Summiert alle gesetzten Punkte eines Punkteblatts.
     * 
     * @param sheet Das zu bewertende Punkteblatt
     * @return Gesamtpunktzahl
     */
    private static int totalScore(ScoreSheet sheet) {
        int sum = 0;
        for (ScoreCategory c : ScoreCategory.values()) {
            Integer v = sheet.getScore(c);
            if (v != null) sum += v.intValue();
        }
        return sum;
    }
}
