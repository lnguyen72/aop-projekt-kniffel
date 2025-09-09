package view;

public interface GameView {
    void updateDice(int[] diceValues);
    void updateScores();
    void showMessage(String message);
    void setPresenter(GamePresenter presenter);

    // 🧍‍♂️ neuen Spieler anzeigen
    void setCurrentPlayer(String playerName);
}
