package actions;

import utilities.User;

/**
 * The ExitAction class represents an action where a user exits from the application.
 * This action will mark the user's task as complete and terminate the program.
 */
public class ExitAction implements Action {

    /**
     * Executes the exit action for the given user.
     * The user is marked as having completed their task, and the program exits.
     *
     * @param user The user performing the exit action.
     * @return This method returns null, as the program will terminate after execution.
     */
    public String execute(User user) {
        user.setComplete(true);
        System.out.println("Thank you for visiting the Hogwarts Library of FIT2099!");
        System.exit(0);
        return null;
    }

    /**
     * Provides a description of the exit action for menu display.
     *
     * @return A string representing the description of the exit action.
     */
    public String menuDescription() {
        return "Exit from the Hogwarts Library";
    }
}

