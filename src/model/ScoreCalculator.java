package model;

import java.util.*;

/**
 * Berechnet die Punkte fuer verschiedene Kniffel-Kategorien.
 * Implementiert die Regeln fuer alle verfuegbaren Kategorien.
 */
public class ScoreCalculator {

    /**
     * Berechnet die Punkte fuer eine bestimmte Kategorie.
     * 
     * @param category Die zu bewertende Kategorie
     * @param diceValues Liste der Wuerfelwerte
     * @return Erreichte Punkte
     */
    public int calculateScore(ScoreCategory category, List<Integer> diceValues) {
        switch (category) {
            case EINSEN: return calcNumber(diceValues, 1);
            case ZWEIEN: return calcNumber(diceValues, 2);
            case DREIEN: return calcNumber(diceValues, 3);
            case VIEREN: return calcNumber(diceValues, 4);
            case FUENFEN: return calcNumber(diceValues, 5);
            case SECHSEN: return calcNumber(diceValues, 6);
            case DREIERPASCH: return calcOfAKind(diceValues, 3);
            case VIERERPASCH: return calcOfAKind(diceValues, 4);
            case FULL_HOUSE: return calcFullHouse(diceValues) ? 25 : 0;
            case KLEINE_STRASSE: return hasSmallStraight(diceValues) ? 30 : 0;
            case GROSSE_STRASSE: return hasLargeStraight(diceValues) ? 40 : 0;
            case KNIFFEL: return isYahtzee(diceValues) ? 50 : 0;
            case CHANCE: return calcChance(diceValues);
            default: return 0;
        }
    }

    /**
     * Berechnet die Summe einer bestimmten Zahl.
     * 
     * @param dice Wuerfelwerte
     * @param number Die zu zaehlende Zahl
     * @return Summe aller Vorkommen der Zahl
     */
    private int calcNumber(List<Integer> dice, int number) {
        int sum = 0;
        for (int v : dice) {
            if (v == number) sum += v;
        }
        return sum;
    }

    /**
     * Berechnet Punkte fuer X-er-Pasch (mindestens X gleiche Zahlen).
     * 
     * @param dice Wuerfelwerte
     * @param count Mindestanzahl gleicher Zahlen
     * @return Summe aller Wuerfel wenn Bedingung erfuellt, sonst 0
     */
    private int calcOfAKind(List<Integer> dice, int count) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : dice) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() >= count) {
                int sum = 0;
                for (int v : dice) sum += v;
                return sum;
            }
        }
        return 0;
    }

    /**
     * Prueft, ob ein Full House vorliegt (3 gleiche + 2 gleiche).
     * 
     * @param dice Wuerfelwerte
     * @return true wenn Full House, false sonst
     */
    private boolean calcFullHouse(List<Integer> dice) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : dice) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }
        return freq.containsValue(3) && freq.containsValue(2);
    }

    /**
     * Prueft, ob eine kleine Strasse vorliegt (4 aufeinanderfolgende Zahlen).
     * 
     * @param dice Wuerfelwerte
     * @return true wenn kleine Strasse, false sonst
     */
    private boolean hasSmallStraight(List<Integer> dice) {
        Set<Integer> set = new HashSet<>(dice);
        return (set.contains(1) && set.contains(2) && set.contains(3) && set.contains(4)) ||
               (set.contains(2) && set.contains(3) && set.contains(4) && set.contains(5)) ||
               (set.contains(3) && set.contains(4) && set.contains(5) && set.contains(6));
    }

    /**
     * Prueft, ob eine grosse Strasse vorliegt (5 aufeinanderfolgende Zahlen).
     * 
     * @param dice Wuerfelwerte
     * @return true wenn grosse Strasse, false sonst
     */
    private boolean hasLargeStraight(List<Integer> dice) {
        Set<Integer> set = new HashSet<>(dice);
        return (set.containsAll(Arrays.asList(1,2,3,4,5)) ||
                set.containsAll(Arrays.asList(2,3,4,5,6)));
    }

    /**
     * Prueft, ob ein Kniffel vorliegt (alle 5 Wuerfel gleich).
     * 
     * @param dice Wuerfelwerte
     * @return true wenn Kniffel, false sonst
     */
    private boolean isYahtzee(List<Integer> dice) {
        int first = dice.get(0);
        for (int v : dice) {
            if (v != first) return false;
        }
        return true;
    }

    /**
     * Berechnet die Chance (Summe aller Wuerfel).
     * 
     * @param dice Wuerfelwerte
     * @return Summe aller Werte
     */
    private int calcChance(List<Integer> dice) {
        int sum = 0;
        for (int v : dice) sum += v;
        return sum;
    }
}
