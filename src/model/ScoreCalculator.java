package model;

import java.util.*;

public class ScoreCalculator {

    public int calculateScore(ScoreCategory category, List<Integer> diceValues) {
        switch (category) {
            case ONES: return calcNumber(diceValues, 1);
            case TWOS: return calcNumber(diceValues, 2);
            case THREES: return calcNumber(diceValues, 3);
            case FOURS: return calcNumber(diceValues, 4);
            case FIVES: return calcNumber(diceValues, 5);
            case SIXES: return calcNumber(diceValues, 6);
            case THREE_OF_A_KIND: return calcOfAKind(diceValues, 3);
            case FOUR_OF_A_KIND: return calcOfAKind(diceValues, 4);
            case FULL_HOUSE: return calcFullHouse(diceValues);
            case SMALL_STRAIGHT: return calcSmallStraight(diceValues);
            case LARGE_STRAIGHT: return calcLargeStraight(diceValues);
            case KNIFFEL: return calcKniffel(diceValues);
            case CHANCE: return calcChance(diceValues);
            default: return 0;
        }
    }

    // Einser, Zweier, Dreier usw.
    private int calcNumber(List<Integer> dice, int number) {
        return dice.stream().filter(v -> v == number).mapToInt(Integer::intValue).sum();
    }

    // Dreierpasch oder Viererpasch
    private int calcOfAKind(List<Integer> dice, int countNeeded) {
        Map<Integer, Long> freq = getFrequencies(dice);
        for (long freqCount : freq.values()) {
            if (freqCount >= countNeeded) {
                return dice.stream().mapToInt(Integer::intValue).sum();
            }
        }
        return 0;
    }

    // Full House (3 + 2)
    private int calcFullHouse(List<Integer> dice) {
        Map<Integer, Long> freq = getFrequencies(dice);
        boolean hasThree = freq.containsValue(3L);
        boolean hasTwo = freq.containsValue(2L);
        return (hasThree && hasTwo) ? 25 : 0;
    }

    // Kleine Straße (4 aufeinanderfolgende Zahlen)
    private int calcSmallStraight(List<Integer> dice) {
        Set<Integer> unique = new HashSet<>(dice);
        if (unique.containsAll(Arrays.asList(1,2,3,4))) return 30;
        if (unique.containsAll(Arrays.asList(2,3,4,5))) return 30;
        if (unique.containsAll(Arrays.asList(3,4,5,6))) return 30;
        return 0;
    }

    // Große Straße (5 aufeinanderfolgende Zahlen)
    private int calcLargeStraight(List<Integer> dice) {
        Set<Integer> unique = new HashSet<>(dice);
        if (unique.containsAll(Arrays.asList(1,2,3,4,5))) return 40;
        if (unique.containsAll(Arrays.asList(2,3,4,5,6))) return 40;
        return 0;
    }

    // Kniffel (5 gleiche Zahlen)
    private int calcKniffel(List<Integer> dice) {
        Map<Integer, Long> freq = getFrequencies(dice);
        return freq.containsValue(5L) ? 50 : 0;
    }

    // Chance (Summe aller Würfel)
    private int calcChance(List<Integer> dice) {
        return dice.stream().mapToInt(Integer::intValue).sum();
    }

    // Hilfsmethode: Häufigkeiten zählen
    private Map<Integer, Long> getFrequencies(List<Integer> dice) {
        Map<Integer, Long> freq = new HashMap<>();
        for (int v : dice) {
            freq.put(v, freq.getOrDefault(v, 0L) + 1);
        }
        return freq;
    }
}
