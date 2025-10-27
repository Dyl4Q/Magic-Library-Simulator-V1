package utilities;

import actions.Action;

import java.util.*;

/**
 * Provides functionality to display a menu of actions and handle user selection.
 */
public class Menu {
    /**
     * Displays a menu of actions to the user and returns the selected action.
     *
     * @param actions A list of `Action` objects representing the available actions.
     * @return The `Action` selected by the user.
     */
    public static Action showMenu(List<Action> actions) {
        Scanner scanner = new Scanner(System.in);
        List<Character> freeChars = new ArrayList<>();
        Map<Character, Action> keyToActionMap = new HashMap<>();

        // Initialize free characters from 'a' to 'z'
        for (char j = 'a'; j <= 'z'; j++) {
            freeChars.add(j);
        }

        // Map each action to a unique character
        for (Action action : actions) {
            char c = freeChars.get(0);
            freeChars.remove(Character.valueOf(c));
            keyToActionMap.put(c, action);
            System.out.println(c + ": " + action.menuDescription());
        }

        char key;
        do {
            key = scanner.next().charAt(0);
        } while (!keyToActionMap.containsKey(key));

        return keyToActionMap.get(key);
    }
}
