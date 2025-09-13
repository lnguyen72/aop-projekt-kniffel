package model;

import java.util.EnumMap;
import java.util.Map;

public class ScoreSheet {
    private final Map<ScoreCategory, Integer> scores = new EnumMap<>(ScoreCategory.class);

    public void setScore(ScoreCategory category, int score) {
        scores.put(category, score);
    }

    public Integer getScore(ScoreCategory category) {
        return scores.getOrDefault(category, null);
    }

    public boolean isCategoryUsed(ScoreCategory category) {
        return scores.containsKey(category);
    }

    // Pruefen, ob alle Kategorien gefuellt sind
    public boolean isFull() {
        return scores.size() == ScoreCategory.values().length;
    }

    // Alles loeschen (für Restart)
    public void clear() {
        scores.clear();
    }

    //  Summe aller Punkte
    public int getTotalScore() {
        return scores.values().stream().mapToInt(Integer::intValue).sum();
    }
}
