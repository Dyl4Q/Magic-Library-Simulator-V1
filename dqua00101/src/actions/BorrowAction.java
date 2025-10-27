package actions;

import books.Borrowable;
import utilities.User;

/**
 * The BorrowAction class represents an action where a user borrows a magic book.
 * This action is designed to be performed by entities that can borrow books.
 */
public class BorrowAction implements Action {
    private Borrowable magicBook;

    /**
     * Constructs a BorrowAction with the specified magic book.
     *
     * @param magicBook The book to be borrowed, which must implement the Borrowable interface.
     */
    public BorrowAction(Borrowable magicBook) {
        this.magicBook = magicBook;
    }

    /**
     * Executes the borrow action for the given user.
     * The user borrows the specified magic book.
     *
     * @param user The user performing the borrow action.
     * @return A string indicating the result of the borrow action.
     */
    public String execute(User user) {
        this.magicBook.borrow(user);
        return String.format("User has borrowed %s for several days, and has returned it to the magic library.", this.magicBook);
    }

    /**
     * Provides a description of the borrow action for menu display.
     *
     * @return A string representing the description of the borrow action.
     */
    public String menuDescription() {
        return String.format("Borrow Book " + this.magicBook);
    }
}