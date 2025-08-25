package gerald.model.states.screens;

import com.badlogic.gdx.physics.box2d.World;

import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.State;

public abstract class Screen extends State {
    protected World world;
    protected GameState currentState;

    protected Screen(GameStateManager gsm) {
        super(gsm);
    }

    protected void resetCamera(float width, float height) {
        // Update camera's viewport dimensions
        cam.viewportWidth = width;
        cam.viewportHeight = height;

        // Set camera position
        cam.position.set(cam.viewportWidth / 2, cam.viewportHeight / 2, 0);
        cam.update();
    }
}
