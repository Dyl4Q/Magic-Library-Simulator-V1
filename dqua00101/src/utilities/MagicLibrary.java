package utilities;

import actions.*;
import library.GeminiLibrarian;
import library.Librarian;
import library.LibrarianOne;
import library.LibrarianTwo;
import books.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the Magic Library at Hogwarts in the FIT2099 course. This class
 * manages the collection of magic books, user interactions, and librarians.
 */
public class MagicLibrary {
    private ArrayList<MagicBook> magicBooks;
    private User user;
    private ArrayList<Librarian> librarians;

    /**
     * Constructs a new `MagicLibrary` instance, initializing the book collection,
     * user, and librarian list.
     */
    public MagicLibrary() {
        this.magicBooks = new ArrayList<>();
        this.user = new User();
        this.librarians = new ArrayList<>();
    }

    /**
     * Adds predefined magic books to the library's collection.
     */
    public void createBooks() {
        this.magicBooks.add(new SpellBook("Charms of Defence and Deterrence", "Catullus Spangle", 20));
        this.magicBooks.add(new SpellBook("Essential Defence Against the Dark Arts", "Arsenius Jigger", 40));
        this.magicBooks.add(new HerbAndPotionBook("Goshawk's Guide to Herbology", "Miranda Goshawk", 10));
        this.magicBooks.add(new HerbAndPotionBook("Magical Drafts and Potions", "Arsenius Jigger", 30));
        this.magicBooks.add(new AncientMagicBook("Hogwarts: A History", "Bathilda Bagshot", 80));
        this.magicBooks.add(new AncientMagicBook("Scars of Salem: Essays on the Witch Trials of 1692", "Carlos Eduardos", 80));
        this.magicBooks.add(new DarkArtBook("Magick Moste Evile", "Godelot", 100));
        this.magicBooks.add(new DarkArtBook("Secrets of the Darkest Art", "Owle Bullock", 200));
    }

    /**
     * Adds predefined librarians to the library.
     */
    public void createLibrarians() {
        this.librarians.add(new LibrarianOne());
        this.librarians.add(new LibrarianTwo());
        this.librarians.add(new GeminiLibrarian());
    }

    /**
     * Prints the status of the Magic Library, including creating books, librarians,
     * and setting up actions in the menu.
     */
    public void printStatus() {
        System.out.println("Welcome to Hogwarts Library of FIT2099!");
        createBooks();
        createLibrarians();
        addActionsToMenu();
        System.out.println("Thank you for visiting Hogwarts Library of FIT2099!");
    }

    /**
     * The main method of the application. Initializes the `MagicLibrary` instance
     * and prints its status.
     *
     * @param args Command-line arguments passed to the application.
     *             This parameter is unused in this application.
     */
    public static void main(String[] args) {
        MagicLibrary library = new MagicLibrary();
        library.printStatus();
    }

    /**
     * Adds available actions to the menu and executes the selected action until the user
     * indicates completion.
     */
    public void addActionsToMenu() {
        while (!user.getComplete()) {
            List<Action> actions = new ArrayList<>();

            List<ActionCapable> actionCapables = new ArrayList<>();
            actionCapables.add(user);
            actionCapables.addAll(librarians);
            actionCapables.addAll(magicBooks);
            for (ActionCapable actionCapable : actionCapables) {
                actions.addAll(actionCapable.allowableActions());
            }

            System.out.println("---------------------------------------");
            Action action = Menu.showMenu(actions);
            System.out.println(action.execute(user));
        }
    }
}
