package model;

import java.util.Random;

/** Haelt 5 Wuerfel und Operationen darauf. */
public class DiceSet {
    private final Dice[] dice = {
        new Dice(), new Dice(), new Dice(), new Dice(), new Dice()
    };
    private final Random rnd = new Random();

    public Dice[] getAll() { return dice; }

    public int[] values() {
        int[] v = new int[dice.length];
        for (int i = 0; i < dice.length; i++) v[i] = dice[i].getValue();
        return v;
    }

    public void resetHolds() {
        for (Dice d : dice) d.setHeld(false);
    }

    /** Leert alle Wuerfel (value=0)  ohne setValue(0)! */
    public void resetValues() {
        for (Dice d : dice) d.clear();
    }

    /** Wuerfelt alle nicht gehaltenen Wuerfel neu (1..6). */
    public void rollUnheld() {
        for (Dice d : dice) {
            if (!d.isHeld()) {
                d.setValue(1 + rnd.nextInt(6));
            }
        }
    }
}
