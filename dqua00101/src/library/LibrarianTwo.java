package library;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a specific librarian with a set of predefined monologues.
 * This librarian provides various inspirational quotes or wisdom through its `speak` method.
 */
public class LibrarianTwo extends Librarian {
    private ArrayList<String> monologues = new ArrayList<>();

    /**
     * Constructs a `LibrarianTwo` object with a predefined name ("Librarian Two")
     * and initializes a list of monologues.
     */
    public LibrarianTwo() {
        super("Librarian Two");
        monologues.add("It does not do to dwell on dreams and forget to live, remember that.");
        monologues.add("The world had ended, so why had the battle not stopped?");
        monologues.add("Do not pity the dead, Harry. Pity the living, and above all, all those who live without love.");
        monologues.add("I am not worried, Harry. I am with you.");
    }

    /**
     * Returns a random monologue from the list of predefined monologues.
     * The selection is made using a random index, ensuring that a different monologue
     * may be returned each time the method is called.
     *
     * @return A randomly selected monologue from the list.
     */
    @Override
    public String speak() {
        return monologues.get(new Random().nextInt(monologues.size()));
    }
}
