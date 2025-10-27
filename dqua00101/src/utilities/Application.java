package utilities;

/**
 * Entry point of the application. This class contains the `main` method,
 * which is the entry point of the Java application.
 */
public class Application {

    /**
     * The main method of the application. It initializes the `MagicLibrary`
     * instance and prints its status.
     *
     * @param args Command-line arguments passed to the application.
     *             This parameter is unused in this application.
     */
    public static void main(String[] args) {
        MagicLibrary magicLibrary = new MagicLibrary();
        magicLibrary.printStatus();
    }
}
