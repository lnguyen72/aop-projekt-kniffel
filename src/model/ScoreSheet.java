package model;

import java.util.EnumMap;
import java.util.Map;

/**
 * Repraesentiert das Punkteblatt eines Spielers.
 * Verwaltet die Punkte fuer alle verfuegbaren Kategorien.
 */
public class ScoreSheet {
    private final Map<ScoreCategory, Integer> scores = new EnumMap<>(ScoreCategory.class);

    /**
     * Setzt die Punkte fuer eine bestimmte Kategorie.
     * 
     * @param category Die Kategorie
     * @param score Die Punkte
     */
    public void setScore(ScoreCategory category, int score) {
        scores.put(category, score);
    }

    /**
     * Gibt die Punkte fuer eine Kategorie zurueck.
     * 
     * @param category Die Kategorie
     * @return Punkte oder null wenn nicht gesetzt
     */
    public Integer getScore(ScoreCategory category) {
        return scores.getOrDefault(category, null);
    }

    /**
     * Prueft, ob eine Kategorie bereits verwendet wurde.
     * 
     * @param category Die zu pruefende Kategorie
     * @return true wenn bereits gesetzt, false sonst
     */
    public boolean isCategoryUsed(ScoreCategory category) {
        return scores.containsKey(category);
    }

    /**
     * Prueft, ob alle Kategorien ausgefuellt sind.
     * 
     * @return true wenn vollstaendig, false sonst
     */
    public boolean isFull() {
        return scores.size() == ScoreCategory.values().length;
    }

    /**
     * Loescht alle Eintraege (fuer Neustart).
     */
    public void clear() {
        scores.clear();
    }

    /**
     * Berechnet die Gesamtpunktzahl.
     * 
     * @return Summe aller gesetzten Punkte
     */
    public int getTotalScore() {
        return scores.values().stream().mapToInt(Integer::intValue).sum();
    }
}
