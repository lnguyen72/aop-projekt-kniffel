package model;

/**
 * Repraesentiert einen Spieler im Kniffel-Spiel.
 * Jeder Spieler hat einen Namen und ein Punkteblatt.
 */
public class Player {
    private final String name;
    private final ScoreSheet scoreSheet;

    /**
     * Erstellt einen neuen Spieler mit dem angegebenen Namen.
     * 
     * @param name Name des Spielers (darf nicht null oder leer sein)
     * @throws IllegalArgumentException wenn der Name ungueltig ist
     */
    public Player(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Spieler muss einen Namen haben");
        }
        this.name = name;
        this.scoreSheet = new ScoreSheet();
    }

    /**
     * Gibt den Namen des Spielers zurueck.
     * 
     * @return Spielername
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt das Punkteblatt des Spielers zurueck.
     * 
     * @return ScoreSheet-Objekt
     */
    public ScoreSheet getScoreSheet() {
        return scoreSheet;
    }

    /**
     * Gibt die Gesamtpunktzahl des Spielers zurueck.
     * 
     * @return Summe aller Punkte
     */
    public int getTotalScore() {
        return scoreSheet.getTotalScore();
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', totalScore=" + getTotalScore() + "}";
    }
}
