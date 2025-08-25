package gerald.entities.pickUp;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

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
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.pickup.Chest;

public class ChestTest {
    private Chest chest;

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
    public void setUp() throws Exception {
        World world = new World(new Vector2(0, 0), false);
        chest = new Chest(world, 0, 0, 0);
    }

    @Test
    public void initializeTest() {
        // when
        Body body = chest.getBody();
        boolean isOpen = chest.isOpen();

        // then - should return something / body and chest is looked
        assertNotNull(body);
        assertFalse(isOpen);
    }

    @Test
    public void drawTest(){
        // given - mock
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        chest.draw(sb);
        // then - verify the draw method gets called
        verify(sb).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    @Test
    public void openChestTest(){
        // given - in the beginning chest should not be open
        boolean isOpen = chest.isOpen();
        assertFalse(isOpen);
        // when
        chest.openChest();
        // then - the chest should be open
        boolean newOpen = chest.isOpen();
        assertTrue(newOpen);
    }
}
