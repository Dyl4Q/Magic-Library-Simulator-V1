package actions;

import utilities.User;

import java.util.List;

/**
 * The Action interface represents an action that can be executed by a user.
 * Classes implementing this interface must define the behavior of the action
 * and provide a description of the action for menu display.
 */
public interface Action {

    /**
     * Executes the action for the given user.
     *
     * @param user The user for whom the action is being executed.
     * @return A string representing the result or outcome of the action.
     */

    String execute(User user);

    /**
     * Provides a description of the action that can be displayed in a menu.
     *
     * @return A string representing the description of the action.
     */

    String menuDescription();

    /**
     * The ActionCapable interface represents an entity that can perform actions.
     * Implementing classes must provide a list of allowable actions that the entity can perform.
     */

    interface ActionCapable {

        /**
         * Returns a list of allowable actions for the entity.
         *
         * @return A list of Action objects that the entity is allowed to perform.
         */
        List<Action> allowableActions();
    }
}