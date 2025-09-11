package model;

import java.util.Random;

public class Dice {
    private final Random random = new Random();
    private int value;
    private boolean held;

    public void roll() {
        value = random.nextInt(6) + 1;
    }

    public int getValue() { return value; }

    public void setValue(int value) {
        if (value < 1 || value > 6) throw new IllegalArgumentException("Value must be 1-6");
        this.value = value;
    }

    public boolean isHeld() { return held; }
    public void setHeld(boolean held) { this.held = held; }
}
