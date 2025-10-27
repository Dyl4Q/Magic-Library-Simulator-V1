package books;

import actions.Action;
import actions.ActionCapable;
import actions.ReadAction;
import utilities.User;

import java.util.ArrayList;
import java.util.List;

/**
 * The MagicBook class represents an abstract base class for various types of magic books.
 * It contains common attributes and methods for handling books in the magic library,
 * including the ability to read the book and perform actions associated with it.
 */
public abstract class MagicBook implements ActionCapable {
    private String id;
    private String title;
    private String author;

    /**
     * Constructs a MagicBook with the specified ID, title, and author.
     *
     * @param id     The unique identifier for the book.
     * @param title  The title of the book.
     * @param author The author of the book.
     */
    public MagicBook(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    /**
     * Provides a string representation of the MagicBook, including its title, author, and ID.
     *
     * @return A string describing the book.
     */
    @Override
    public String toString() {
        return String.format("Title: %s | Author: %s | ID: %s", this.title, this.author, this.id);
    }

    /**
     * Retrieves the unique identifier of the MagicBook.
     *
     * @return The ID of the book.
     */
    public String getID() {
        return this.id;
    }

    /**
     * Sets the unique identifier of the MagicBook.
     *
     * @param id The new ID for the book.
     */
    public void setID(String id) {
        this.id = id;
    }

    /**
     * Abstract method that must be implemented by subclasses.
     * Defines the action to be performed when the book is read by a user.
     *
     * @param user The user reading the book.
     */
    public abstract void read(User user);

    /**
     * Retrieves a list of actions that can be performed with the MagicBook.
     * By default, this includes the ReadAction for the book.
     *
     * @return A list of Action objects that can be performed with the book.
     */
    @Override
    public List<Action> allowableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new ReadAction(this));
        return actions;
    }
}
