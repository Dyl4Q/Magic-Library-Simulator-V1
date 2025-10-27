package actions;

import java.util.List;

/**
 * The ActionCapable interface represents an entity capable of performing actions.
 * Classes that implement this interface must define the allowable actions that the entity can perform.
 */
public interface ActionCapable {

    /**
     * Retrieves a list of allowable actions for the entity.
     *
     * @return A list of Action objects representing the actions the entity is allowed to perform.
     */
    List<Action> allowableActions();
}