package actions;

import utilities.User;
import books.MagicBook;

/**
 * The ReadAction class represents an action where a user reads a magic book.
 * This action will invoke the book's reading mechanism, potentially affecting the user's attributes.
 */
public class ReadAction implements Action {
    private MagicBook magicBook;

    /**
     * Constructs a ReadAction with the specified magic book.
     *
     * @param magicBook The book that will be read, which must be a subclass of MagicBook.
     */
    public ReadAction(MagicBook magicBook) {
        this.magicBook = magicBook;
    }

    /**
     * Executes the read action for the given user.
     * The user reads the magic book, and their magic points and dark magic points may be updated.
     *
     * @param user The user performing the read action.
     * @return A string summarizing the user's updated magic and dark magic points after reading the book.
     */
    @Override
    public String execute(User user) {
        magicBook.read(user);

        int userNewMagicPoint = user.getMagicPoint();
        int userNewDarkMagicPoint = user.getDarkMagicPoint();

        return String.format("User now has %s magic points and %s dark magic points.", userNewMagicPoint, userNewDarkMagicPoint);
    }

    /**
     * Provides a description of the read action for menu display.
     *
     * @return A string representing the description of the read action.
     */
    @Override
    public String menuDescription() {
        return "Read book " + this.magicBook;
    }
}
