package model;

import java.util.ArrayList;
import java.util.List;

public class DiceSet {
    private final List<Die> dice = new ArrayList<>();

    public DiceSet() {
        for (int i = 0; i < 5; i++) dice.add(new Die());
    }

    public List<Die> getDice() {
        return dice;
    }

    public int[] getValues() {
        return dice.stream().mapToInt(Die::getValue).toArray();
    }

    public void rollUnheld() {
        for (Die die : dice) {
            if (!die.isHeld()) die.roll();
        }
    }

    public void resetHolds() {
        for (Die die : dice) {
            die.setHeld(false);
        }
    }

    public void resetValues() {
        for (Die die : dice) {
            die.setValue(0); // Optional: Würfel leer darstellen
        }
    }

    public Die getDie(int index) {
        return dice.get(index);
    }
}
