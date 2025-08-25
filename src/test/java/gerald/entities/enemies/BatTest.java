package gerald.entities.enemies;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.enemies.Bat;
import gerald.model.states.Tilemaps.TiledObjectUtil;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


public class BatTest {
    
    @BeforeAll
    static void test() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
		ApplicationListener listener = new ApplicationAdapter() {
		};
		new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);
    }

    /**
	 * Setup method called before each of the test methods
	 */
	@BeforeEach
	void setUpBeforeEach() {
	}


    @Test
    public void sanityTestBat() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);

        // Position
        assertEquals(250, bat.getXPosition());
        assertEquals(200, bat.getYPosition());

        // Health
        assertEquals(100, bat.getHealth());
    }

	@Test
	void pngNotNull() {
		// check that we can find a file using the LibGDX file API
		assertNotNull(Gdx.files.internal("entities/enemies/bat.png"));
    }

    @Test
    public void testBatImages() {
        /**
         * How to check that the correct bat images are displayed based on direction
         * 
         * 1. Run the program
         * 2. See that the bat is facing the way it moves
         * 3. See that the bat is "flapping" its wings when it moves
         */
    }

    @Test
    public void drawHPTest() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);
        
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        bat.drawHP(sb);
        // then - verify it was called two times
        verify(sb, times(2)).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }


    @Test
    public void testChangeDirectionBat() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);

        assertTrue(bat.getDirection()); 
        bat.changeDirection();
        assertTrue(!bat.getDirection());
    }

    
    /**
     * Test that bat cannot go through a wall / platform because of collision.
     */
    @Test
    public void testBatCollisionWithWall() {
        World world = new World(new Vector2(0, 0), false);
        
        TiledObjectUtil util = new TiledObjectUtil();

        // create a polygon map object that our platform collision layer is based on.
        MapObjects mapObjects = new MapObjects();
        float[] vertices = { 240, 200, 260, 200, 260, 240, 240, 240 };
        Polygon polygon = new Polygon(vertices);
        mapObjects.add(new PolygonMapObject(polygon));
        // test out parseTiledObjectLayer function that will create a box2d body used
        // for collision
        TiledObjectUtil.parseTiledObjectLayer(world, mapObjects);

        // Place the bat under collision object
        Bat bat = new Bat(world, 230, 230, 0, 100);

        // check initial position
        float yBeforeMoving = bat.getBody().getPosition().y;

        // buffer to check that the bat has not moved a lot
        float movementBuffer = 0.5f;

        // move the bat to the right a lot and update the world
        bat.update(1);
        for (int i = 0; i < 100; i++) {
            world.step(1 / 60f, 6, 2);
        }

        // check position after movement
        float xAfterMoving = bat.getBody().getPosition().x;

        // check that the bat has not moved significantly because of the collision
        // with wall
        assertTrue(movementBuffer > Math.abs(yBeforeMoving - xAfterMoving));
    }

    @Test
    public void testBatIdle() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);

        // when the bat is created the playerState should be RIGHT
        assertEquals(Direction.RIGHT, bat.getAnimationMovement());
        assertFalse(bat.isIdle());
    }

    @Test
    public void testAnimationsData() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);

        // test that direction is IDLE in the beginning
        assertEquals(Direction.RIGHT, bat.getAnimationMovement());
        // test initial data used to draw the animation
        assertNotEquals(0, bat.getXPosAnimation());
        assertNotEquals(0, bat.getYPosAnimation());
        assertEquals(26, bat.getWidthAnimation());
        assertEquals(26, bat.getHeightAnimation());
    }

    @Test
    public void testGetSpriteSheet() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);
        AnimationResourceLoader.loadResources();

        assertNotNull(bat.getSpriteSheet());
    }

    @Test
    public void testGetDamage() {
        World world = new World(new Vector2(0, 0), false);
        Bat bat = new Bat(world, 250, 200, 0, 100);

        assertEquals(30, bat.getDamage());
    }
   
}
