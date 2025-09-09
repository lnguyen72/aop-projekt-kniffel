package view;

import model.Die;
import model.Game;
import model.Player;
import model.ScoreCategory;

public class GamePresenter {
    private final Game game;
    private final GameView view;

    public GamePresenter(Game game, GameView view) {
        this.game = game;
        this.view = view;
        view.setPresenter(this);

        // Beim Start anzeigen, wer anfängt
        view.setCurrentPlayer(game.getCurrentPlayer().getName());
        view.updateDice(game.getDiceValues());
        view.updateScores();
    }

    // 🎲 Würfeln
    public void onRollDice() {
        try {
            game.rollDice();
            view.updateDice(game.getDiceValues());
        } catch (IllegalStateException ex) {
            view.showMessage(ex.getMessage());
        }
    }

    // ✅ Kategorie eintragen
    public void onCategorySelected(ScoreCategory category) {
        try {
            game.scoreCurrentPlayer(category);
            view.updateScores(); // Tabelle aktualisieren

            if (game.isGameOver()) {
                Player winner = game.getWinner();
                view.showMessage("Spiel vorbei! Gewinner: " + winner.getName() +
                        " mit " + winner.getTotalScore() + " Punkten.");
            } else {
                // Neuen Spieler anzeigen
                view.setCurrentPlayer(game.getCurrentPlayer().getName());
            }
        } catch (Exception ex) {
            view.showMessage(ex.getMessage());
        }
    }

    // 🎯 Würfel halten/freigeben
    public void onToggleHoldDie(int index) {
        Die die = game.getDiceSet().getDie(index);
        die.setHeld(!die.isHeld());
        view.updateDice(game.getDiceValues());
    }

    // 🔍 Status eines Würfels abfragen
    public boolean isDieHeld(int index) {
        return game.getDiceSet().getDie(index).isHeld();
    }

    // 🔄 Neues Spiel starten
    public void onRestartGame() {
        game.reset();
        view.updateScores();
        view.updateDice(game.getDiceValues());
        view.setCurrentPlayer(game.getCurrentPlayer().getName());
    }
    
    public Game getGame() {
        return game;
    }

}
