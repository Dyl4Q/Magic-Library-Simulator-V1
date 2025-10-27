package utilities;

import actions.Action;
import actions.ExitAction;
import books.Status;
import actions.ActionCapable;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the library system with attributes and capabilities.
 */
public class User implements ActionCapable {
    private int magicPoint;
    private int darkMagicPoint;
    private final Set<Enum<Status>> capabilitySet = new HashSet<>();
    private boolean complete;

    /**
     * Constructs a new User with initial magic points and dark magic points set to zero.
     */
    public User() {
        this.magicPoint = 0;
        this.darkMagicPoint = 0;
    }

    /**
     * Gets the user's current magic points.
     *
     * @return The number of magic points the user has.
     */
    public int getMagicPoint() {
        return this.magicPoint;
    }

    /**
     * Adds a specified amount of magic points to the user's total.
     *
     * @param addPoints The number of magic points to add.
     */
    public void addMagicPoint(int addPoints) {
        this.magicPoint += addPoints;
    }

    /**
     * Gets the user's current dark magic points.
     *
     * @return The number of dark magic points the user has.
     */
    public int getDarkMagicPoint() {
        return this.darkMagicPoint;
    }

    /**
     * Adds a specified amount of dark magic points to the user's total.
     *
     * @param addPoints The number of dark magic points to add.
     */
    public void addDarkMagicPoint(int addPoints) {
        this.darkMagicPoint += addPoints;
    }

    /**
     * Deducts a specified amount of dark magic points from the user's total.
     *
     * @param minusPoints The number of dark magic points to deduct.
     */
    public void deductDarkMagicPoint(int minusPoints) {
        this.darkMagicPoint -= minusPoints;
    }

    /**
     * Checks if the user has completed their current tasks or goals.
     *
     * @return True if the user has completed their tasks, false otherwise.
     */
    public boolean getComplete() {
        return this.complete;
    }

    /**
     * Sets the user's completion status.
     *
     * @param complete True if the user has completed their tasks, false otherwise.
     */
    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    /**
     * Checks if the user has a specific capability.
     *
     * @param capability The capability to check for.
     * @return True if the user has the capability, false otherwise.
     */
    public boolean hasCapability(Enum<Status> capability) {
        return capabilitySet.contains(capability);
    }

    /**
     * Adds a capability to the user's set of capabilities.
     *
     * @param capability The capability to add.
     */
    public void addCapability(Enum<Status> capability) {
        if (!hasCapability(capability)) {
            capabilitySet.add(capability);
        }
    }

    /**
     * Removes a capability from the user's set of capabilities.
     *
     * @param capability The capability to remove.
     */
    public void removeCapability(Enum<Status> capability) {
        if (hasCapability(capability)) {
            capabilitySet.remove(capability);
        }
    }

    /**
     * Returns a list of actions that the user can perform.
     *
     * @return A list of actions, including an ExitAction.
     */
    public List<Action> allowableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new ExitAction());
        return actions;
    }
}
