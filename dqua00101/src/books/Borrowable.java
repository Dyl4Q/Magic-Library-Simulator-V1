package books;

import utilities.User;

/**
 * The Borrowable interface represents an entity that can be borrowed by a user.
 * Classes implementing this interface must define the borrowing behavior.
 */
public interface Borrowable {

    /**
     * Allows the user to borrow the item.
     * The method should define what happens when a user borrows the item.
     *
     * @param user The user who is borrowing the item.
     */
    void borrow(User user);
}
