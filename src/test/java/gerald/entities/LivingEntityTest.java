package gerald.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;

import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.LivingEntity;
import gerald.model.entities.enemies.Bat;

public class LivingEntityTest {
    
    @BeforeAll
    static void test() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
		ApplicationListener listener = new ApplicationAdapter() {
		};
		new HeadlessApplication(listener, config);

    }

    /**
	 * Setup method called before each of the test methods
	 */
	@BeforeEach
	void setUpBeforeEach() {
	}

    @Test
    public void testGetHealth() {
        World world = new World(new Vector2(0, 0), false);
        int health = 100;
        LivingEntity bat = new Bat(world, 250, 200, 0, health);

        assertEquals(health, bat.getHealth());
    }


    @Test
    public void testReduceHealth() {
        World world = new World(new Vector2(0, 0), false);
        LivingEntity bat = new Bat(world, 250, 200, 0, 100);

        bat.reduceHealth(20);
        assertEquals(80, bat.getHealth());

        bat.reduceHealth(20);
        assertEquals(60, bat.getHealth());
    }

    @Test
    public void testSetFullHealth() {
        World world = new World(new Vector2(0, 0), false);
        LivingEntity bat = new Bat(world, 250, 200, 0, 100);

        bat.reduceHealth(20);
        assertEquals(80, bat.getHealth());

        bat.setFullHealth(100);
        assertEquals(100, bat.getHealth());
    }
}

