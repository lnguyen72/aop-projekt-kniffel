package model;

import java.util.Random;

/**
 * Verwaltet einen Satz von 5 Wuerfeln und deren Operationen.
 * Bietet Methoden zum Wuerfeln, Halten und Zuruecksetzen.
 */
public class DiceSet {
    private final Dice[] dice = {
        new Dice(), new Dice(), new Dice(), new Dice(), new Dice()
    };
    private final Random rnd = new Random();

    /**
     * Gibt alle Wuerfel als Array zurueck.
     * 
     * @return Array mit allen 5 Wuerfeln
     */
    public Dice[] getAll() { 
        return dice; 
    }

    /**
     * Gibt die aktuellen Werte aller Wuerfel als Array zurueck.
     * 
     * @return Array mit den Wuerfelwerten
     */
    public int[] values() {
        int[] v = new int[dice.length];
        for (int i = 0; i < dice.length; i++) {
            v[i] = dice[i].getValue();
        }
        return v;
    }

    /**
     * Hebt das Halten aller Wuerfel auf.
     */
    public void resetHolds() {
        for (Dice d : dice) {
            d.setHeld(false);
        }
    }

    /**
     * Leert alle Wuerfel (setzt Wert auf 0) ohne Validierung.
     * Hebt auch das Halten auf.
     */
    public void resetValues() {
        for (Dice d : dice) {
            d.clear();
        }
    }

    /**
     * Wuerfelt alle nicht gehaltenen Wuerfel neu.
     * Generiert Werte zwischen 1 und 6.
     */
    public void rollUnheld() {
        for (Dice d : dice) {
            if (!d.isHeld()) {
                d.setValue(1 + rnd.nextInt(6));
            }
        }
    }
}
