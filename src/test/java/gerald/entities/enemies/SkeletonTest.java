package gerald.entities.enemies;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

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
import gerald.model.entities.enemies.Skeleton;
import gerald.model.states.Tilemaps.TiledObjectUtil;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


public class SkeletonTest {
    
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
    public void sanityTestSkeleton() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);

        // Position
        assertEquals(250, skeleton.getXPosition());
        assertEquals(200, skeleton.getYPosition());

        // Health
        assertEquals(100, skeleton.getHealth());
    }

	@Test
	void pngNotNull() {
		// check that we can find a file using the LibGDX file API
		assertNotNull(Gdx.files.internal("entities/enemies/warrior_skeleton.png"));
    }

    @Test
    public void testSkeletonImages() {
        /**
         * How to check that the correct Skeleton images are displayed based on direction
         * 
         * 1. Run the program
         * 2. See that the skeleton is facing the way it moves
         * 3. See that the bat is moving it's limbs when it moves
         */
    }

    @Test
    public void drawHPTest() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);
        
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        skeleton.drawHP(sb);
        // then - verify it was called two times
        verify(sb, times(2)).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    @Test
    public void testChangeDirectionSkeleton() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);

        assertTrue(skeleton.getDirection()); 
        skeleton.changeDirection();
        assertTrue(!skeleton.getDirection());
    }


    /**
     * Test that bat cannot go through a wall / platform because of collision.
     */
    @Test
    public void testSkeletonCollisionWithWall() {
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

        // Place the skeleton under collision object
        Skeleton skeleton = new Skeleton(world, 230, 230, 0, 100);

        // check initial position
        float yBeforeMoving = skeleton.getBody().getPosition().y;

        // buffer to check that the skeleton has not moved a lot
        float movementBuffer = 0.5f;

        // move the skeleton to the right a lot and update the world
        skeleton.update(1);
        for (int i = 0; i < 100; i++) {
            world.step(1 / 60f, 6, 2);
        }

        // check position after movement
        float xAfterMoving = skeleton.getBody().getPosition().x;

        // check that the skeleton has not moved significantly because of the collision
        // with wall
        assertTrue(movementBuffer > Math.abs(yBeforeMoving - xAfterMoving));
    }

    @Test
    public void testSkeletonIdle() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);

        // when the skeleton is created the Direction should be RIGHT
        assertEquals(Direction.RIGHT, skeleton.getAnimationMovement());
        assertFalse(skeleton.isIdle());
    }

    @Test
    public void testAnimationsData() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);

        // test that direction is RIGHT in the beginning
        assertEquals(Direction.RIGHT, skeleton.getAnimationMovement());
        // test initial data used to draw the animation
        assertNotEquals(0, skeleton.getXPosAnimation());
        assertNotEquals(0, skeleton.getYPosAnimation());
        assertEquals(26, skeleton.getWidthAnimation());
        assertEquals(26, skeleton.getHeightAnimation());
    }

    @Test
    public void testGetSpriteSheet() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);
        AnimationResourceLoader.loadResources();

        assertNotNull(skeleton.getSpriteSheet());
    }

    @Test
    public void testGetDamage() {
        World world = new World(new Vector2(0, 0), false);
        Skeleton skeleton = new Skeleton(world, 250, 200, 0, 100);

        assertEquals(30, skeleton.getDamage());
    }
   
}
