package actions;

import utilities.User;
import library.Librarian;

/**
 * The TalkAction class represents an action where a user talks to a librarian.
 * This action invokes the librarian's speaking mechanism to interact with the user.
 */
public class TalkAction implements Action {
    private Librarian librarian;

    /**
     * Constructs a TalkAction with the specified librarian.
     *
     * @param librarian The librarian that the user will talk to.
     */
    public TalkAction(Librarian librarian) {
        this.librarian = librarian;
    }

    /**
     * Executes the talk action for the given user.
     * The user will interact with the librarian, who responds with a message.
     *
     * @param user The user performing the talk action.
     * @return A string containing the librarian's response.
     */
    @Override
    public String execute(User user) {
        return librarian.speak();
    }

    /**
     * Provides a description of the talk action for menu display.
     *
     * @return A string representing the description of the talk action, including the librarian's name.
     */
    @Override
    public String menuDescription() {
        return String.format("Talk to %s", librarian.getName());
    }
}
