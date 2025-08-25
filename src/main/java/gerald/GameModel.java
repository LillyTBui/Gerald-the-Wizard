package gerald;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.states.GameStateManager;
import gerald.model.states.levels.LVL1;
import gerald.model.states.levels.LVL2;
import gerald.model.states.levels.LVLFinal;
import gerald.model.states.levels.Tutorial;
import gerald.model.states.screens.GameLore;
import gerald.model.states.screens.GameWin;
import gerald.model.states.screens.Menu;
import gerald.model.states.screens.MenuSettings;
import gerald.view.animation.AnimationManager;
import gerald.view.animation.AnimationResourceLoader;

public class GameModel extends ApplicationAdapter {
    private GameStateManager gsm;
    private SpriteBatch batch;
    private World world;

    @Override
    public void create() {
        gsm = new GameStateManager();
        batch = new SpriteBatch();
        Gdx.gl.glClearColor(0, 0, 0, 1);

        // initialize animations
        AnimationResourceLoader.loadResources();
        AnimationManager.initializeAnimations();

        this.world = new World(new Vector2(0, 0), false);
        gsm.push(new Menu(gsm, world));

        // The following are to test the different states of the game. Please use 'gsm.push(new Menu(gsm, world));' above to geth the full experience from the menu.

        //gsm.push(new LVLFinal(gsm, new World(new Vector2(0, 0), false)));
        // gsm.push(new GameWin(gnew World(new Vector2(0, 0)sm, world));
        // gsm.push(new GameLore(gsm, world));
        // gsm.push(new MenuSettings(gsm, world));
        // gsm.push(new LVL2(gsm, world));
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        gsm.update(Gdx.graphics.getDeltaTime());
        gsm.render(batch);
    }

    @Override
    public void dispose() {
        AnimationResourceLoader.dispose();
        gsm.dispose();
        System.exit(0);
    }

    @Override
    public void resize(int width, int height) {
        gsm.resize(width, height);
    }

}
