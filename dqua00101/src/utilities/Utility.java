package utilities;

import java.util.Random;

/**
 * Provides utility functions for common operations.
 */
public class Utility {
    /**
     * Generates a random integer within a specified range.
     *
     * @param lower The lower bound of the range (inclusive).
     * @param upper The upper bound of the range (exclusive).
     * @return A random integer between lower (inclusive) and upper (exclusive).
     */
    public static int generateRandomInt(int lower, int upper) {
        Random rand = new Random();
        return rand.nextInt(upper - lower) + lower;
    }
}
