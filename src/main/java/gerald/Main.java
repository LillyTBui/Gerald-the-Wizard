package gerald;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

import gerald.model.Constants;

public class Main {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration cfg = new Lwjgl3ApplicationConfiguration();
        initialize(cfg);
        new Lwjgl3Application(new GameModel(), cfg);
    }

    /**
     * Initializes the Lwjgl3ApplicationConfiguration with the appropriate settings.
     * Sets the window title, window mode, window size limits, and typing delay
     * based on the operating system.
     *
     * @param cfg The Lwjgl3ApplicationConfiguration to be initialized.
     */
    private static void initialize(Lwjgl3ApplicationConfiguration cfg){
        String os = System.getProperty("os.name");

        if (os.startsWith("Mac")) {
            cfg.setWindowSizeLimits(600, 600, 800, 800);
            Constants.typingDelay = 0.1f;
        }

        cfg.setTitle("The Book of Tearum Foliarum Saculum");
        cfg.setWindowedMode(Constants.GAME_WIDTH, Constants.GAME_HEIGHT);
        cfg.setResizable(true);
    }
}