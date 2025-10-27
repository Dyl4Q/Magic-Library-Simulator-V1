package books;

import utilities.User;
import utilities.Utility;

/**
 * The AncientMagicBook class represents a type of magic book that grants ancient wisdom and magic points to the user.
 * This book can also remove curses from the user if they possess the CURSED status.
 */
public class AncientMagicBook extends MagicBook {
    private int magicPoint;
    private Status STATUS;

    /**
     * Constructs an AncientMagicBook with the specified title, author, and magic points.
     *
     * @param title      The title of the book.
     * @param author     The author of the book.
     * @param magicPoint The magic points associated with the book.
     */
    public AncientMagicBook(String title, String author, int magicPoint) {
        super("Empty", title, author);
        this.magicPoint = magicPoint;
        this.STATUS = Status.ANCIENT_WISDOM;
        this.setID(String.valueOf(Utility.generateRandomInt(1, 100)));
    }

    /**
     * Provides a string representation of the AncientMagicBook, including its magic points and type.
     *
     * @return A string describing the book, its magic points, and its status.
     */
    @Override
    public String toString() {
        String msgString = super.toString();
        return msgString + " | Magic Point: " + this.magicPoint + " | Book Type: " + this.STATUS;
    }

    /**
     * Reads the AncientMagicBook and applies its effects on the user.
     * If the user is cursed, the curse is removed, and dark magic points are deducted.
     * The user gains magic points and the ancient wisdom status.
     *
     * @param user The user reading the book.
     */
    @Override
    public void read(User user) {
        if (user.hasCapability(Status.CURSED)) {
            System.out.println("I am feeling much better!");
            user.deductDarkMagicPoint(this.magicPoint);
            user.removeCapability(Status.CURSED);
        }
        user.addMagicPoint(this.magicPoint);
        user.addCapability(this.STATUS);
    }
}
