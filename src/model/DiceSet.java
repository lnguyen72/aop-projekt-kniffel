package model;

import java.util.ArrayList;
import java.util.List;

public class DiceSet {
    private final List<Dice> dice = new ArrayList<>();

    public DiceSet() {
        for (int i = 0; i < 5; i++) dice.add(new Dice());
    }

    public List<Dice> getDice() {
        return dice;
    }

    public int[] getValues() {
        return dice.stream().mapToInt(Dice::getValue).toArray();
    }

    public void rollUnheld() {
        for (Dice dice : dice) {
            if (!dice.isHeld()) dice.roll();
        }
    }

    public void resetHolds() {
        for (Dice dice : dice) {
            dice.setHeld(false);
        }
    }

    public void resetValues() {
        for (Dice dice : dice) {
            dice.setValue(0); // Optional: Würfel leer darstellen
        }
    }

    public Dice getDice(int index) {
        return dice.get(index);
    }
}
