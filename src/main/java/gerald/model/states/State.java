package gerald.model.states;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Class that each game levels and screens need to extend. It has a common
 * game state manager, and methods they need to implement.
 * <p>
 * <h4>SOURCE CODE:</h4>
 * <ul>
 * <li>Author: Brent Aureli Codes</li>
 * <li>Date: 04.07.2015</li>
 * <li>Title: Part 2: Game States - Make Video Games w/ LibGDX: Flappy Bird</li>
 * <li>URL: https://www.youtube.com/watch?v=gR88EZEXEQg</li>
 * </ul>
 * </p>
 */
public abstract class State {
    // camera used to follow the player around in the game
    protected OrthographicCamera cam;
    protected GameStateManager gsm;

    protected State(GameStateManager gsm) {
        this.gsm = gsm;
        cam = new OrthographicCamera();
    }

    /**
     * Called when the method should update. Takes in delta time which is the time
     * elapsed between the current frame and previous frame.
     * 
     * @param dt - delta time
     */
    public abstract void update(float dt);

    /**
     * Draws things on the screen. Need to use SpriteBatch as a container for
     * anything that we need to draw. Everything we draw must be placed between
     * SpriteBatch.begin() and SpriteBatch.end().
     * 
     * @param sb - SpriteBatch
     */
    public abstract void render(SpriteBatch sb);

    /**
     * Dispose all used resources like textures, images, music. This is to avoid
     * memory leaks.
     */
    public abstract void dispose();

    /**
     * Updates the class with the new width and height dimensions.
     * 
     * @param width - new width
     * @param height - new height
     */
    public abstract void resize(int width, int height);

}
