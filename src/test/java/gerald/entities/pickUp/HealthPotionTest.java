package gerald.entities.pickUp;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.pickup.HealthPotion;;

public class HealthPotionTest {
    
    @BeforeAll
    static void test() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
		ApplicationListener listener = new ApplicationAdapter() {
		};
		new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);

    }
    
    @Test
	void pngNotNull() {
		// check that we can find a file using the LibGDX file API
		assertNotNull(Gdx.files.internal("entities/potions/potion_green.png"));
    }

    @Test
    public void testDisposeHealthPotion() {
        World world = new World(new Vector2(0, 0), false);
        HealthPotion potion = new HealthPotion(world, 250, 200, 0);

        potion.dispose();
    }

    @Test
    public void testGetBody() {
        World world = new World(new Vector2(0, 0), false);
        HealthPotion potion = new HealthPotion(world, 250, 200, 0);

        assertNotNull(potion.getBody());
    }

}
