package library;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a specific librarian with a set of predefined monologues.
 * This librarian provides various inspirational quotes or wisdom through its `speak` method.
 */
public class LibrarianOne extends Librarian {
    private ArrayList<String> monologues = new ArrayList<>();

    /**
     * Constructs a `LibrarianOne` object with a predefined name ("Librarian One")
     * and initializes a list of monologues.
     */
    public LibrarianOne() {
        super("Librarian One");
        monologues.add("We are only as strong as we are united, as weak as we are divided.");
        monologues.add("Words are, in my not-so-humble opinion, our most inexhaustible source of magic. Capable of both inflicting injury, and remedying it.");
        monologues.add("While we may come from different places and speak in different tongues, our hearts beat as one.");
        monologues.add("It is our choices, Harry, that show what we truly are, far more than our abilities.");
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
