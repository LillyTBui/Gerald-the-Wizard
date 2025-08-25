package gerald.model.states;

import java.util.Iterator;
import java.util.Stack;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Class that manages the states for our game. The {@link GameStateManager} will
 * switch between states during the game by adding or removing them, and call
 * their update and render methods.
 * <p>
 * <h4>SOURCE CODE:</h4>
 * <ul>
 * <li>Author: Brent Aureli Codes</li>
 * <li>Date: 04.07.2015</li>
 * <li>Title: Part 3: Game State Manager - Make Video Games w/ LibGDX: Flappy
 * Bird</li>
 * <li>URL: https://www.youtube.com/watch?v=24p1Mvx6KFg</li>
 * </ul>
 * </p>
 */
public class GameStateManager {
    private Stack<State> states;

    public GameStateManager() {
        states = new Stack<>();
    }

    /**
     * Add new state.
     * 
     * @param state
     */
    public void push(State state) {
        states.push(state);
    }

    /**
     * Remove the last state.
     */
    public void pop() {
        states.pop();
    }

    /**
     * Remove the last state and add a new state.
     * 
     * @param state - new state to be added
     */
    public void set(State state) {
        states.pop();
        states.push(state);

    }

    /**
     * Call the update method of the state in the foreground.
     * 
     * @param dt - delta time
     */
    public void update(float dt) {
        states.peek().update(dt);
    }

    /**
     * Calls the resize method of the state in the foreground with the new width and
     * height.
     * 
     * @param width  - new width
     * @param height - new height
     */
    public void resize(int width, int height) {
        states.peek().resize(width, height);
    }

    /**
     * Call the render method of the state in the foreground.
     * 
     * @param sb
     */
    public void render(SpriteBatch sb) {
        states.peek().render(sb);
    }

    /**
     * Call the dispose method of all states to remove used resources.
     */
    public void dispose() {
        Iterator<State> iterator = states.iterator();

        while (iterator.hasNext()) {
            iterator.next().dispose();
        }
    }
}
