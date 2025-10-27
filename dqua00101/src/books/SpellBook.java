package books;

import actions.Action;
import actions.BorrowAction;
import utilities.User;
import utilities.Utility;

import java.util.List;

/**
 * The SpellBook class represents a type of magic book focused on spells.
 * This book provides magic points to the user and can be borrowed.
 * It also includes additional behavior when the book is read based on the user's capabilities.
 */
public class SpellBook extends MagicBook implements Borrowable {
    private int magicPoint;

    /**
     * Constructs a SpellBook with the specified title, author, and magic points.
     *
     * @param title       The title of the book.
     * @param author      The author of the book.
     * @param magicPoint  The magic points associated with the book.
     */
    public SpellBook(String title, String author, int magicPoint) {
        super("Empty", title, author);
        this.magicPoint = magicPoint;
        this.setID(String.valueOf(Utility.generateRandomInt(200, 300)));
    }

    /**
     * Provides a string representation of the SpellBook, including its magic points.
     *
     * @return A string describing the book and its magic points.
     */
    @Override
    public String toString() {
        String msgString = super.toString();
        return msgString + " | Magic Point: " + this.magicPoint;
    }

    /**
     * Allows the user to borrow the SpellBook.
     * The user gains magic points when borrowing the book.
     *
     * @param user The user borrowing the book.
     */
    @Override
    public void borrow(User user) {
        user.addMagicPoint(this.magicPoint);
    }

    /**
     * Retrieves a list of actions that can be performed with the SpellBook.
     * This includes borrowing the book.
     *
     * @return A list of Action objects, including a BorrowAction.
     */
    @Override
    public List<Action> allowableActions() {
        List<Action> actions = super.allowableActions();
        actions.add(new BorrowAction(this));
        return actions;
    }

    /**
     * Reads the SpellBook and applies its effects on the user.
     * If the user is cursed, they cannot read the book and a message is displayed.
     * If the user has the ANCIENT_WISDOM capability, the magic points are doubled.
     * The user gains magic points from the book.
     *
     * @param user The user reading the book.
     */
    @Override
    public void read(User user) {
        if (user.hasCapability(Status.CURSED)) {
            System.out.println("You are cursed! You cannot read this book!");
            return;
        } else if (user.hasCapability(Status.ANCIENT_WISDOM)) {
            System.out.println("After reading the ancient magic books, I can now understand more!");
            this.magicPoint *= 2;
        }
        user.addMagicPoint(this.magicPoint);
    }
}
