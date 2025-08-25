package gerald.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.player.Player;
import gerald.model.states.Tilemaps.TiledObjectUtil;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

/**
 * Testing the {@link Player}.
 * (Run using `mvn test`)
 */
public class PlayerTest {
    private Player player;
    private World world;
    private boolean isColliding = false;

    @BeforeAll
    static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationAdapter() {
        };
        new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);
    }

    @BeforeEach
    public void setUp() {
        this.world = new World(new Vector2(0, 0), false);
        this.player = new Player(world, 250, 200, 0, 100);
    }

    @Test
    public void sanityTestPlayer() {
        // Position
        assertEquals(250, player.getXPosition());
        assertEquals(200, player.getYPosition());

        // Health
        assertEquals(100, player.getHealth());

        // Wand should be false in the beginning
        assertFalse(player.getHasWand());
        // Change variable to be true and check that it gets updated with new value
        player.setHasWand(true);
        assertTrue(player.getHasWand());
    }

    @Test
    public void testPlayerImages() {
        /**
         * How to check that the correct player images are displayed based on
         * direction
         *
         * 1. Run the program
         * 2. See that they player is facing towards you, that is the start position
         * 3. Hold the right arrow button and see that the player is moving to the
         * right
         * 4. Hold the left arrow button and see that the player is moving to the left
         * 5. Hold the up arrow button and see that the player is moving to up
         * 6. Hold the down arrow button and see that the player is moving to down
         */
    }

    @Test
    public void testChangeSpriteSheet() {
        /**
         * How to check that the spritesheet of the player changes when he picks up
         * the
         * wand
         *
         * 1. Run the program
         * 2. Find the wand
         * 3. Pick up the wand
         * 4. See that the spritesheet is changed and the player has a yellow wand in
         * his hand
         */
    }

    @Test
    public void testChangeSpriteSheet2() {
        // given - in the beginning the player does not have a wand
        assertFalse(player.getHasWand());
        AnimationResourceLoader.loadResources();
        Texture initialSheet = player.getSpriteSheet();
        assertNotNull(initialSheet); // texture is not null with headless application

        // when - change sheet
        player.changeSpriteSheet();

        // then - player should have a wand and spriteSheet should be different
        assertTrue(player.getHasWand());
        Texture newSheet = player.getSpriteSheet();
        assertNotEquals(initialSheet, newSheet);
    }

    @Test
    public void drawHPTest() {
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        player.drawHP(sb);
        // then - verify it was called two times
        verify(sb, times(2)).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    /**
     * Test that player cannot go through a wall / platform because of collision.
     */
    @Test
    public void testPlayerCollisionWithWall() {
        TiledObjectUtil util = new TiledObjectUtil();

        // create a polygon map object that our platform collision layer is based on.
        MapObjects mapObjects = new MapObjects();
        float[] vertices = { 240, 200, 260, 200, 260, 240, 240, 240 };
        Polygon polygon = new Polygon(vertices);
        mapObjects.add(new PolygonMapObject(polygon));
        // test out parseTiledObjectLayer function that will create a box2d body used
        // for collision
        TiledObjectUtil.parseTiledObjectLayer(world, mapObjects);

        // Place player under collision object
        Player player = new Player(world, 250, 180, 0, 100);

        // check initial position
        float yBeforeMoving = player.getBody().getPosition().y;

        // buffer to check that the player has not moved a lot
        float movementBuffer = 0.5f;

        // set move up to true
        player.setMoveUp(true);

        // move the player up a lot and update the world
        player.update(1);
        for (int i = 0; i < 100; i++) {
            world.step(1 / 60f, 6, 2);
        }

        // check position after movement
        float yAfterMoving = player.getBody().getPosition().y;

        // check that the player has not moved significantly because of the collision
        // with wall
        assertTrue(movementBuffer > Math.abs(yBeforeMoving - yAfterMoving));
    }

    /**
     * Test if player is placed on a wall / platform, the contact listener is
     * reacting because it is a collision.
     */
    @Test
    public void testPlayerCollisionWithWall2() {
        // create a polygon map object that our platform collision layer is based on.
        MapObjects mapObjects = new MapObjects();
        float[] vertices = { 240, 200, 260, 200, 260, 240, 240, 240 };
        Polygon polygon = new Polygon(vertices);
        mapObjects.add(new PolygonMapObject(polygon));
        // test out parseTiledObjectLayer function that will create a box2d body used
        // for collision
        TiledObjectUtil.parseTiledObjectLayer(world, mapObjects);

        // Place player on collision object
        new Player(world, 250, 210, 0, 100);

        // set contact listener to get contact information between box2d objects
        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {
            }

            @Override
            public void endContact(Contact contact) {
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
                short firstBit = contact.getFixtureA().getFilterData().categoryBits;
                short secondBit = contact.getFixtureB().getFilterData().categoryBits;

                // Checks if player hits wall
                if ((firstBit | secondBit) == (Constants.BIT_WALL | Constants.BIT_PLAYER)) {
                    isColliding = true;
                }
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
            }
        });

        // update world that will trigger contact listener
        world.step(1 / 60f, 6, 2);

        // check that isColliding variable is updated because the player and wall is
        // colliding
        assertTrue(isColliding);
    }

    @Test
    public void testPlayerMoveRight() {
        // check initial values:
        // default direction is IDLE
        assertEquals(Direction.IDLE, player.getAnimationMovement());
        float xBeforeMoving = player.getBody().getPosition().x;
        float xVelocityBefore = player.getBody().getLinearVelocity().x;

        // set move right to true
        player.setMoveRight(true);

        // update player and update world
        player.update(1);
        world.step(1 / 60f, 6, 2);

        // check values afterwards:
        float xAfterMoving = player.getBody().getPosition().x;
        float xVelocityAfter = player.getBody().getLinearVelocity().x;

        // check that the direction is updated from IDLE to RIGHT
        assertEquals(Direction.RIGHT, player.getAnimationMovement());
        // check that the player has moved to the right
        assertTrue(xAfterMoving > xBeforeMoving);
        // check that the velocity is increased by 100. Because in update we have
        // horizontalForce += 100 * delta and in this test delta is 1.
        assertEquals(xVelocityBefore + 100, xVelocityAfter);
    }

    @Test
    public void testPlayerMoveLeft() {
        // check initial values:
        // default direction is IDLE
        assertEquals(Direction.IDLE, player.getAnimationMovement());
        float xBeforeMoving = player.getBody().getPosition().x;
        float xVelocityBefore = player.getBody().getLinearVelocity().x;

        // set move left to true
        player.setMoveLeft(true);

        // update player and update world
        player.update(1);
        world.step(1 / 60f, 6, 2);

        // check values afterwards:
        float xAfterMoving = player.getBody().getPosition().x;
        float xVelocityAfter = player.getBody().getLinearVelocity().x;

        // check that the direction is updated from IDLE to LEFT
        assertEquals(Direction.LEFT, player.getAnimationMovement());
        // check that the player has moved to the right
        assertTrue(xBeforeMoving > xAfterMoving);
        // check that the velocity is decreased by 100. Because in update we have
        // horizontalForce -= 100 * delta and in this test delta is 1.
        assertEquals(xVelocityBefore - 100, xVelocityAfter);
    }

    @Test
    public void testPlayerMoveUp() {
        // check initial values:
        // default direction is IDLE
        assertEquals(Direction.IDLE, player.getAnimationMovement());
        float yBeforeMoving = player.getBody().getPosition().y;
        float yVelocityBefore = player.getBody().getLinearVelocity().y;

        // set move up to true
        player.setMoveUp(true);

        // update player and update world
        player.update(1);
        world.step(1 / 60f, 6, 2);

        // check values afterwards:
        float yAfterMoving = player.getBody().getPosition().y;
        float yVelocityAfter = player.getBody().getLinearVelocity().y;

        // check that the direction is updated from IDLE to UP
        assertEquals(Direction.UP, player.getAnimationMovement());
        // check that the player has moved to the right
        assertTrue(yAfterMoving > yBeforeMoving);
        // check that the velocity is increased by 100. Because in update we have
        // verticalForce += 100 * delta and in this test delta is 1.
        assertEquals(yVelocityBefore + 100, yVelocityAfter);
    }

    @Test
    public void testPlayerMoveDown() {
        // check initial values:
        // default direction is IDLE
        assertEquals(Direction.IDLE, player.getAnimationMovement());
        float yBeforeMoving = player.getBody().getPosition().y;
        float yVelocityBefore = player.getBody().getLinearVelocity().y;

        // set move down to true
        player.setMoveDown(true);

        // update player and update world
        player.update(1);
        world.step(1 / 60f, 6, 2);

        // check values afterwards:
        float yAfterMoving = player.getBody().getPosition().y;
        float yVelocityAfter = player.getBody().getLinearVelocity().y;

        // check that the player state is updated from IDLE to DOWN
        assertEquals(Direction.DOWN, player.getAnimationMovement());
        // check that the player has moved to the right
        assertTrue(yBeforeMoving > yAfterMoving);
        // check that the velocity is decreased by 100. Because in update we have
        // verticalForce -= 100 * delta and in this test delta is 1.
        assertEquals(yVelocityBefore - 100, yVelocityAfter);
    }

    @Test
    public void testPlayerIdle() {
        // when the player is created the playerState should be IDLE
        assertEquals(Direction.IDLE, player.getAnimationMovement());

        // when calling the update method the idle variable should be true
        player.update(1);
        assertTrue(player.isIdle());

        // when the player is moving the idle variable should be false
        player.setMoveDown(true);
        player.update(1);
        assertFalse(player.isIdle());
    }

    @Test
    public void testAnimationsData() {
        // test that direction is IDLE in the beginning
        assertEquals(Direction.IDLE, player.getAnimationMovement());
        // test initial data used to draw the animation
        assertNotEquals(0, player.getXPosAnimation());
        assertNotEquals(0, player.getYPosAnimation());
        assertEquals(26, player.getWidthAnimation());
        assertEquals(26, player.getHeightAnimation());
    }
}
