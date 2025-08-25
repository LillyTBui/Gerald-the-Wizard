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
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class BossDragonTest {
    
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
		assertNotNull(Gdx.files.internal("entities/enemies/flying_dragon.png"));
    }

    @Test
    public void drawHPTest() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);
        
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        boss.drawHP(sb);
        // then - verify it was called two times
        verify(sb, times(2)).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    @Test
    public void testBossMoveLeft() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        // check initial values:
        // default direction is IDLE
        assertEquals(Direction.IDLE, boss.getAnimationMovement());
        float xBeforeMoving = boss.getBody().getPosition().x;
        float xVelocityBefore = boss.getBody().getLinearVelocity().x;

        boss.setMoveLeft();

        // update boss and update world
        boss.update(1);
        world.step(1 / 60f, 6, 2);

        // check values afterwards:
        float xAfterMoving = boss.getBody().getPosition().x;
        float xVelocityAfter = boss.getBody().getLinearVelocity().x;

        // check that the direction is updated from IDLE to LEFT
        assertEquals(Direction.LEFT, boss.getAnimationMovement());
        // check that the boss has moved to the right
        assertTrue(xBeforeMoving > xAfterMoving);
        // check that the velocity is decreased, because in update we have
        // horizontalForce -= 140 * delta and in this test delta is 1.
        assertTrue(xVelocityBefore > xVelocityAfter);

        // If you set the horizontalForce to be horizontalForce -= 100 * delta, then
        // assertEquals(xVelocityBefore - 100, xVelocityAfter) should pass. Since we use
        // decrease use 140 instead of 100, we get a decimal, so it is difficult to
        // test with assertEquals
    }

    @Test
    public void testBossMoveRight() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        assertEquals(Direction.IDLE, boss.getAnimationMovement());
        float xBeforeMoving = boss.getBody().getPosition().x;
        float xVelocityBefore = boss.getBody().getLinearVelocity().x;

        boss.setMoveRight();

        boss.update(1);
        world.step(1 / 60f, 6, 2);

        float xAfterMoving = boss.getBody().getPosition().x;
        float xVelocityAfter = boss.getBody().getLinearVelocity().x;

        assertEquals(Direction.RIGHT, boss.getAnimationMovement());
        assertTrue(xAfterMoving > xBeforeMoving);
        assertTrue(xVelocityBefore < xVelocityAfter); // because we use set horizontalForce += 140 * dt in update
    }


    @Test
    public void testBossMoveUp() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        assertEquals(Direction.IDLE, boss.getAnimationMovement());
        float yBeforeMoving = boss.getBody().getPosition().y;
        float yVelocityBefore = boss.getBody().getLinearVelocity().y;

        boss.setMoveUp();

        boss.update(1);
        world.step(1 / 60f, 6, 2);

        float yAfterMoving = boss.getBody().getPosition().y;
        float yVelocityAfter = boss.getBody().getLinearVelocity().y;

        assertEquals(Direction.UP, boss.getAnimationMovement());
        assertTrue(yAfterMoving > yBeforeMoving);
        assertTrue(yVelocityBefore < yVelocityAfter); // because we set verticalForce += 140 * dt in update
    }

    @Test
    public void testBossMoveDown() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        assertEquals(Direction.IDLE, boss.getAnimationMovement());
        float yBeforeMoving = boss.getBody().getPosition().y;
        float yVelocityBefore = boss.getBody().getLinearVelocity().y;

        boss.setMoveDown();

        boss.update(1);
        world.step(1 / 60f, 6, 2);

        float yAfterMoving = boss.getBody().getPosition().y;
        float yVelocityAfter = boss.getBody().getLinearVelocity().y;

        assertEquals(Direction.DOWN, boss.getAnimationMovement());
        assertTrue(yBeforeMoving > yAfterMoving);
        assertTrue(yVelocityBefore > yVelocityAfter); // because we set verticalForce -= 140 * dt in update
    }

    @Test
    public void testBossIsIdle() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        // when the bat is created the playerState should be IDLE
        assertEquals(Direction.IDLE, boss.getAnimationMovement());

        assertFalse(boss.isIdle());
    }

    @Test
    public void testAnimationsData() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        // test that direction is IDLE in the beginning
        assertEquals(Direction.IDLE, boss.getAnimationMovement());
        // test initial data used to draw the animation
        assertNotEquals(0, boss.getXPosAnimation());
        assertNotEquals(0, boss.getYPosAnimation());
        assertEquals(70, boss.getWidthAnimation());
        assertEquals(70, boss.getHeightAnimation());
    }

    @Test
    public void testGetSpriteSheet() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);
        AnimationResourceLoader.loadResources();

        assertNotNull(boss.getSpriteSheet());
    }

    @Test
    public void testGetDamage() {
        World world = new World(new Vector2(0, 0), false);
        BossDragon boss = new BossDragon(world, 250, 200, 0, Constants.bossMaxHP);

        assertEquals(30, boss.getDamage());
    }

}
