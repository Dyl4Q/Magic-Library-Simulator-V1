package books;

import actions.Action;
import actions.BorrowAction;
import utilities.User;
import utilities.Utility;

import java.util.List;

/**
 * The DarkArtBook class represents a type of magic book associated with dark magic.
 * This book has dark magic points and a cursed status that affects the user.
 * It can be borrowed by users and provides actions for interacting with it.
 */
public class DarkArtBook extends MagicBook implements Borrowable {
    private int darkMagicPoint;
    private Status STATUS;

    /**
     * Constructs a DarkArtBook with the specified title, author, and dark magic points.
     *
     * @param title         The title of the book.
     * @param author        The author of the book.
     * @param darkMagicPoint The dark magic points associated with the book.
     */
    public DarkArtBook(String title, String author, int darkMagicPoint) {
        super("Empty", title, author);
        this.darkMagicPoint = darkMagicPoint;
        this.STATUS = Status.CURSED;
        this.setID(String.valueOf(Utility.generateRandomInt(300, 400)));
    }

    /**
     * Provides a string representation of the DarkArtBook, including its dark magic points and status.
     *
     * @return A string describing the book, its dark magic points, and its status.
     */
    @Override
    public String toString() {
        String msgString = super.toString();
        return msgString + " | Dark Magic Point: " + this.darkMagicPoint + " | Book Type: " + this.STATUS;
    }

    /**
     * Reads the DarkArtBook and applies its effects on the user.
     * The user gains dark magic points and acquires the CURSED status.
     *
     * @param user The user reading the book.
     */
    @Override
    public void read(User user) {
        user.addDarkMagicPoint(this.darkMagicPoint);
        user.addCapability(this.STATUS);
        System.out.println("You now are cursed!");
    }

    /**
     * Allows the user to borrow the DarkArtBook.
     * The user gains dark magic points and acquires the CURSED status.
     *
     * @param user The user borrowing the book.
     */
    @Override
    public void borrow(User user) {
        user.addDarkMagicPoint(this.darkMagicPoint);
        System.out.println("You now are cursed!");
    }

    /**
     * Retrieves a list of actions that can be performed with the DarkArtBook.
     * This includes borrowing the book.
     *
     * @return A list of Action objects, including a BorrowAction.
     */
    public List<Action> allowableActions() {
        List<Action> actions = super.allowableActions();
        actions.add(new BorrowAction(this));
        return actions;
    }
}
