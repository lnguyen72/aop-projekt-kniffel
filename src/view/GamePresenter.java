package view;

import java.util.List;

import model.Game;
import model.Player;
import model.ScoreCategory;

/**
 * Presenter-Klasse im MVP-Pattern.
 * Verbindet die View mit dem Game-Model und koordiniert die Interaktionen.
 */
public class GamePresenter {

    private final Game game;

    /**
     * Erstellt einen neuen GamePresenter.
     * 
     * @param game Das zu verwaltende Spiel
     */
    public GamePresenter(Game game) {
        this.game = game;
    }

    /**
     * Gibt das verwaltete Spiel zurueck.
     * 
     * @return Das Game-Objekt
     */
    public Game getGame() { 
        return game; 
    }

    /* Aktionen von der View */

    /**
     * Behandelt einen Wuerfelwurf von der View.
     */
    public void onRoll() { 
        game.roll(); 
    }

    /**
     * Startet das Spiel neu.
     */
    public void onRestartGame() { 
        game.reset(); 
    }

    /**
     * Behandelt die Auswahl einer Kategorie durch den Benutzer.
     * 
     * @param category Die ausgewaehlte Kategorie
     */
    public void onCategorySelected(ScoreCategory category) {
        game.scoreCurrentPlayer(category);
    }

    /**
     * Schaltet das Halten eines Wuerfels um.
     * 
     * @param dieIndex Index des Wuerfels (0-4)
     */
    public void onToggleHold(int dieIndex) {
        game.toggleHold(dieIndex);
    }

    /* Status fuer die View */

    /**
     * Prueft, ob ein Wuerfel gehalten wird.
     * 
     * @param dieIndex Index des Wuerfels
     * @return true wenn gehalten, false sonst
     */
    public boolean isDieHeld(int dieIndex) {
        return game.isDiceHeld(dieIndex);
    }

    /**
     * Gibt den Index des aktuellen Spielers zurueck.
     * 
     * @return Index des aktuellen Spielers
     */
    public int getCurrentPlayerIndex() {
        return game.getCurrentPlayerIndex();
    }

    /**
     * Gibt alle Spieler zurueck.
     * 
     * @return Liste aller Spieler
     */
    public List<Player> getPlayers() {
        return game.getPlayers();
    }

    /**
     * Prueft, ob das Spiel beendet ist.
     * 
     * @return true wenn beendet, false sonst
     */
    public boolean isGameOver() { 
        return game.isGameOver(); 
    }

    /**
     * Gibt die Gewinner zurueck.
     * 
     * @return Liste der Gewinner
     */
    public List<Player> getWinners() { 
        return game.getWinners(); 
    }

    /**
     * Gibt die Gewinnerpunktzahl zurueck.
     * 
     * @return Hoechste Punktzahl
     */
    public int getWinnerScore() { 
        return game.getWinnerScore(); 
    }
}
