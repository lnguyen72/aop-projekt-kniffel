package model;

import java.util.Random;

/** Single dice. value==0 means "clear/not rolled". */
public class Dice {
    private final Random random = new Random();
    private int value;       // 0..6 (0 = leer)
    private boolean held;

    public void roll() {
        // only roll if not held
        if (!held) {
            value = random.nextInt(6) + 1; // 1..6
        }
    }

    public int getValue() { return value; }

    /** Strict setter for real dice results only. */
    public void setValue(int value) {
        if (value < 1 || value > 6) throw new IllegalArgumentException("Wert muss zwischen 1 und 6 sein");
        this.value = value;
    }

    public boolean isHeld() { return held; }
    public void setHeld(boolean held) { this.held = held; }

    /** Leert den Wuerfel (ohne Validierung) und hebt das Halten auf. */
    public void clear() {
        this.value = 0;
        this.held = false;
    }
}
