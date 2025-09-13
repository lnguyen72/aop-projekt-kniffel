package view;

/**
 * Interface fuer die Spielfenster-Ansicht.
 * Definiert die Methoden, die von der View implementiert werden muessen.
 */
public interface GameView {
    
    /**
     * Aktualisiert die Anzeige der Wuerfel.
     * 
     * @param diceValues Array mit den Wuerfelwerten
     */
    void updateDice(int[] diceValues);
    
    /**
     * Aktualisiert die Anzeige der Punkte.
     */
    void updateScores();
    
    /**
     * Zeigt eine Nachricht an.
     * 
     * @param message Die anzuzeigende Nachricht
     */
    void showMessage(String message);
    
    /**
     * Setzt den Presenter für diese View.
     * 
     * @param presenter Der zu verwendende Presenter
     */
    void setPresenter(GamePresenter presenter);

    /**
     * Zeigt den aktuellen Spieler an.
     * 
     * @param playerName Name des aktuellen Spielers
     */
    void setCurrentPlayer(String playerName);
}
