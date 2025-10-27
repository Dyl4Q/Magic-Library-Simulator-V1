package library;

import actions.Action;
import actions.TalkAction;
import actions.ActionCapable;

import java.util.ArrayList;
import java.util.List;

/**
 * The Librarian class represents an abstract base class for various types of librarians in the magic library.
 * It includes common attributes and methods for handling librarian actions and interactions.
 */
public abstract class Librarian implements ActionCapable {
    private String name;

    /**
     * Constructs a Librarian with the specified name.
     *
     * @param name The name of the librarian.
     */
    public Librarian(String name) {
        this.name = name;
    }

    /**
     * Retrieves the name of the librarian.
     *
     * @return The name of the librarian.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Abstract method that must be implemented by subclasses.
     * Defines the speech or monologue of the librarian.
     *
     * @return The speech or monologue of the librarian.
     */
    public abstract String speak();

    /**
     * Retrieves a list of actions that can be performed with the Librarian.
     * By default, this includes the TalkAction for the librarian.
     *
     * @return A list of Action objects that can be performed with the librarian.
     */
    @Override
    public List<Action> allowableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new TalkAction(this));
        return actions;
    }
}
