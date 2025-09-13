package model;

import java.util.Random;

/**
 * Repraesentiert einen einzelnen Wuerfel.
 * Der Wert 0 bedeutet "leer/nicht gewuerfelt".
 */
public class Dice {
    private final Random random = new Random();
    private int value;       // 0..6 (0 = leer)
    private boolean held;    // ob der Wuerfel gehalten wird

    /**
     * Wuerfelt den Wuerfel, falls er nicht gehalten wird.
     * Generiert eine Zufallszahl zwischen 1 und 6.
     */
    public void roll() {
        if (!held) {
            value = random.nextInt(6) + 1; // 1..6
        }
    }

    /**
     * Gibt den aktuellen Wert des Wuerfels zurueck.
     * 
     * @return Wuerfelwert (0 = leer, 1-6 = gewuerfelt)
     */
    public int getValue() { 
        return value; 
    }

    /**
     * Setzt den Wuerfelwert direkt (nur fuer gueltige Wuerfelergebnisse).
     * 
     * @param value Neuer Wert (muss zwischen 1 und 6 liegen)
     * @throws IllegalArgumentException wenn der Wert ungueltig ist
     */
    public void setValue(int value) {
        if (value < 1 || value > 6) {
            throw new IllegalArgumentException("Wert muss zwischen 1 und 6 sein");
        }
        this.value = value;
    }

    /**
     * Prueft, ob der Wuerfel gehalten wird.
     * 
     * @return true wenn gehalten, false sonst
     */
    public boolean isHeld() { 
        return held; 
    }

    /**
     * Setzt den Halte-Status des Wuerfels.
     * 
     * @param held true zum Halten, false zum Freigeben
     */
    public void setHeld(boolean held) { 
        this.held = held; 
    }

    /**
     * Leert den Wuerfel (setzt Wert auf 0) und hebt das Halten auf.
     * Wird ohne Validierung ausgefuehrt.
     */
    public void clear() {
        this.value = 0;
        this.held = false;
    }
}
