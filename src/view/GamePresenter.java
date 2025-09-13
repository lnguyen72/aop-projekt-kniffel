package view;

import java.util.List;

import model.Game;
import model.Player;
import model.ScoreCategory;

/** Presenter (MVP): verbindet View mit dem Game-Model. */
public class GamePresenter {

    private final Game game;

    public GamePresenter(Game game) {
        this.game = game;
    }

    public Game getGame() { return game; }

    /* Aktionen von der View */

    public void onRoll() { game.roll(); }

    public void onRestartGame() { game.reset(); }

    public void onCategorySelected(ScoreCategory category) {
        game.scoreCurrentPlayer(category);
    }

    public void onToggleHold(int dieIndex) {
        game.toggleHold(dieIndex);
    }

    /* Status fuer die View */

    public boolean isDieHeld(int dieIndex) {
        return game.isDiceHeld(dieIndex);
    }

    public int getCurrentPlayerIndex() {
        return game.getCurrentPlayerIndex();
    }

    public List<Player> getPlayers() {
        return game.getPlayers();
    }

    public boolean isGameOver() { return game.isGameOver(); }

    public List<Player> getWinners() { return game.getWinners(); }

    public int getWinnerScore() { return game.getWinnerScore(); }
}
