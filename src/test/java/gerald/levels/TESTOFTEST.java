package gerald.levels;
import com.badlogic.gdx.physics.box2d.World;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
    
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.backends.headless.HeadlessNativesLoader;
import com.badlogic.gdx.backends.headless.HeadlessNet;
import com.badlogic.gdx.backends.headless.mock.graphics.MockGraphics;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.GameMap;
import gerald.model.states.levels.LVL1;
import net.bytebuddy.build.EntryPoint;

public class TESTOFTEST {
    
    private World world = new World(new Vector2(0, 0), false);
    private GameStateManager gsm = new GameStateManager();
    
    @BeforeAll
    public static void setupGdx() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationListener() {
			@Override
			public void create() {}

			@Override
			public void resize(int width, int height) {}

			@Override
			public void render() {}

			@Override
			public void pause() {}

			@Override
			public void resume() {}

			@Override
			public void dispose() {}};
        new HeadlessApplication(listener, config);
        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);
        Gdx.gl30 = mock(GL30.class);
        //Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);

        HeadlessApplicationConfiguration config2 = new HeadlessApplicationConfiguration();
        HeadlessNativesLoader.load();
        MockGraphics mockGraphics = new MockGraphics();
        Gdx.graphics = mockGraphics;
        HeadlessNet headlessNet = new HeadlessNet(config2);
        Gdx.net = headlessNet;
        HeadlessFiles headlessFiles = new HeadlessFiles();
        Gdx.files = headlessFiles;
            
    }

        @Test
        public void testDispose() {
            GameMap map = mock(GameMap.class);
            // Create LVL1 instance
            LVL1 lvl = new LVL1(gsm, world, map);

            assertNotNull(lvl);
        }
    }


