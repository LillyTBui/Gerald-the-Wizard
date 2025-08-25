package gerald;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.Texture;

/**
 * Integration tests for resources
 * 
 * (Run using `mvn verify`)
 */
public class GameIT {
    /**
	 * Static method run before everything else
	 */
	@BeforeAll
	static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationListener() {

			@Override
			public void create() {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void resize(int width, int height) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void render() {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void pause() {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void resume() {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void dispose() {
				// TODO Auto-generated method stub
				
			}};
        new HeadlessApplication(listener, config);
        }

	/**
	 * Setup method called before each of the test methods
	 */
	@BeforeEach
	void setUpBeforeEach() {
	}

	@Test
	void testLoadingResources() {
		// check that we can find the resources using the LibGDX file API
		assertNotNull(Gdx.files.internal("entities/player/wizard.png"));
		assertNotNull(Gdx.files.internal("entities/player/wizard_wand.png"));
		assertNotNull(Gdx.files.internal("entities/enemies/flying_dragon.png"));
		assertNotNull(Gdx.files.internal("entities/enemies/bat.png"));
		assertNotNull(Gdx.files.internal("entities/enemies/Rat.png"));
		assertNotNull(Gdx.files.internal("entities/enemies/warrior_skeleton.png"));
		assertNotNull(Gdx.files.internal("spells/fire.png"));
		assertNotNull(Gdx.files.internal("spells/shock.png"));
		assertNotNull(Gdx.files.internal("utils/treasure_chests.png"));
	}

    @Test 
    void testLoadingPlatformResource(){
        // check that we can find the map file using the LibGDX file API
        assertNotNull(Gdx.files.internal("tutorialLevel/tutorialMap.tmx"));
    }
}
