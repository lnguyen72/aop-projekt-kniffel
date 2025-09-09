package model;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public enum ScoreCategory {
    ONES, TWOS, THREES, FOURS, FIVES, SIXES,
    THREE_OF_A_KIND, FOUR_OF_A_KIND, FULL_HOUSE,
    SMALL_STRAIGHT, LARGE_STRAIGHT, KNIFFEL, CHANCE;

    public int calculatePoints(int[] dice) {
        switch (this) {
            case ONES:   return sumOfNumber(dice, 1);
            case TWOS:   return sumOfNumber(dice, 2);
            case THREES: return sumOfNumber(dice, 3);
            case FOURS:  return sumOfNumber(dice, 4);
            case FIVES:  return sumOfNumber(dice, 5);
            case SIXES:  return sumOfNumber(dice, 6);

            case THREE_OF_A_KIND: return hasNOfAKind(dice, 3) ? sumAll(dice) : 0;
            case FOUR_OF_A_KIND:  return hasNOfAKind(dice, 4) ? sumAll(dice) : 0;
            case FULL_HOUSE:      return isFullHouse(dice) ? 25 : 0;
            case SMALL_STRAIGHT:  return isSmallStraight(dice) ? 30 : 0;
            case LARGE_STRAIGHT:  return isLargeStraight(dice) ? 40 : 0;
            case KNIFFEL:         return hasNOfAKind(dice, 5) ? 50 : 0;
            case CHANCE:          return sumAll(dice);
            default: return 0;
        }
    }

    // Hilfsmethoden
    private int sumOfNumber(int[] dice, int number) {
        return Arrays.stream(dice).filter(d -> d == number).sum();
    }

    private int sumAll(int[] dice) {
        return Arrays.stream(dice).sum();
    }

    private boolean hasNOfAKind(int[] dice, int n) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int d : dice) counts.put(d, counts.getOrDefault(d, 0) + 1);
        return counts.values().stream().anyMatch(c -> c >= n);
    }

    private boolean isFullHouse(int[] dice) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int d : dice) counts.put(d, counts.getOrDefault(d, 0) + 1);
        return counts.size() == 2 && counts.containsValue(2) && counts.containsValue(3);
    }

    private boolean isSmallStraight(int[] dice) {
        int[] distinct = Arrays.stream(dice).distinct().sorted().toArray();
        String s = Arrays.toString(distinct);
        return s.contains("1, 2, 3, 4") || s.contains("2, 3, 4, 5") || s.contains("3, 4, 5, 6");
    }

    private boolean isLargeStraight(int[] dice) {
        int[] distinct = Arrays.stream(dice).distinct().sorted().toArray();
        return Arrays.equals(distinct, new int[]{1,2,3,4,5}) ||
               Arrays.equals(distinct, new int[]{2,3,4,5,6});
    }
}
