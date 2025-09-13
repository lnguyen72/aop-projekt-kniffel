package model;

import java.util.List;
import java.util.Random;

/**
 * Repraesentiert einen einzelnen Wuerfel.
 * Der Wert 0 bedeutet "leer/nicht gewuerfelt".
 */
public class Dice {
    private final Random random = new Random();
    private int value;       // 0..6 (0 = leer)
    private boolean held;    // ob der Wuerfel gehalten wird

    // Debug-Funktionalität
    private static boolean debugMode = false;       // globaler Schalter
    private static List<Integer> debugValues = null; // vorgegebene Werte
    private static int debugIndex = 0;              // Position in debugValues
    private boolean debugFixed = false;             // ob dieser Würfel fixiert ist

    /**
     * Wuerfelt den Wuerfel, falls er nicht gehalten wird.
     * Generiert eine Zufallszahl zwischen 1 und 6
     * oder nimmt im Debug-Modus den gesetzten / eingegebenen Wert.
     */
    public void roll() {
        if (held) return;

        if (debugMode && debugValues != null && debugIndex < debugValues.size()) {
            value = debugValues.get(debugIndex++);
            debugFixed = true; // fixieren, damit kein Zufall mehr überschreibt
            return;
        }

        value = random.nextInt(6) + 1; // 1..6
    }    

    public int getValue() { return value; }

    public void setValue(int value) {
        if (value < 1 || value > 6) throw new IllegalArgumentException("Wert muss zwischen 1 und 6 sein");
        this.value = value;
        if (debugMode) debugFixed = true;
    }

    public boolean isHeld() { return held; }

    public void setHeld(boolean held) { this.held = held; }

    public void clear() {
        this.value = 0;
        this.held = false;
        this.debugFixed = false;
    }

    public static void setDebugMode(boolean enabled) {
        debugMode = enabled;
        debugValues = null;
        debugIndex = 0;
    }

    public static boolean isDebugMode() { return debugMode; }

    public static void setDebugValues(List<Integer> values) {
        debugValues = values;
        debugIndex = 0;
    }

    public static void resetDebug() {
        debugValues = null;
        debugIndex = 0;
    }

    public static List<Integer> getDebugValues() {
        return debugValues;
    }
}
