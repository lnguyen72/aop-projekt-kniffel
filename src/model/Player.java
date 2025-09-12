package model;

public class Player {
    private final String name;
    private final ScoreSheet scoreSheet;

    public Player(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Spielername darf nicht leer sein");
        }
        this.name = name;
        this.scoreSheet = new ScoreSheet();
    }

    public String getName() {
        return name;
    }

    public ScoreSheet getScoreSheet() {
        return scoreSheet;
    }

    public int getTotalScore() {
        return scoreSheet.getTotalScore();
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', totalScore=" + getTotalScore() + "}";
    }
}
