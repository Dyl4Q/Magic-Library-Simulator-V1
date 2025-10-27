package books;

import actions.Action;
import actions.BorrowAction;
import utilities.User;
import utilities.Utility;

import java.util.List;

/**
 * The HerbAndPotionBook class represents a type of magic book focused on herbs and potions.
 * This book provides magic points to the user and can be borrowed.
 */
public class HerbAndPotionBook extends MagicBook implements Borrowable {
    private int magicPoint;
    private Status STATUS;

    /**
     * Constructs a HerbAndPotionBook with the specified title, author, and magic points.
     *
     * @param title       The title of the book.
     * @param author      The author of the book.
     * @param magicPoint  The magic points associated with the book.
     */
    public HerbAndPotionBook(String title, String author, int magicPoint) {
        super("Empty", title, author);
        this.magicPoint = magicPoint;
        this.setID(String.valueOf(Utility.generateRandomInt(100, 200)));
    }

    /**
     * Provides a string representation of the HerbAndPotionBook, including its magic points.
     *
     * @return A string describing the book and its magic points.
     */
    @Override
    public String toString() {
        String msgString = super.toString();
        return msgString + " | Magic Point: " + this.magicPoint + " ";
    }

    /**
     * Reads the HerbAndPotionBook and applies its effects on the user.
     * If the user is cursed, they cannot read the book and a message is displayed.
     * Otherwise, the user gains magic points.
     *
     * @param user The user reading the book.
     */
    @Override
    public void read(User user) {
        if (user.hasCapability(Status.CURSED)) {
            System.out.println("You are cursed! You cannot read this book!");
            return;
        }
        user.addMagicPoint(this.magicPoint);
    }

    /**
     * Allows the user to borrow the HerbAndPotionBook.
     * The user gains magic points when borrowing the book.
     *
     * @param user The user borrowing the book.
     */
    @Override
    public void borrow(User user) {
        user.addMagicPoint(this.magicPoint);
    }

    /**
     * Retrieves a list of actions that can be performed with the HerbAndPotionBook.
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
