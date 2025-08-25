package gerald.levels;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;

import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.player.Player;
import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.CellPosition;
import gerald.model.states.levels.Tutorial;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.badlogic.gdx.backends.headless.HeadlessNativesLoader;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Audio;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public class TutorialTest {

    @BeforeAll
    static void test() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
		ApplicationListener listener = new ApplicationAdapter() {
		};
		new HeadlessApplication(listener, config);

        // Initialize LibGDX environment
        Gdx.audio = mock(Audio.class);
        Gdx.app = Mockito.mock(Application.class);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);

        when(Gdx.audio.newSound(Mockito.any())).thenReturn(mock(Sound.class));  
    }


    @Test
    public void testSetOpenChest() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        assertTrue(!tutorial.getOpenChest());
        tutorial.setOpenChest(true);
        assertTrue(tutorial.getOpenChest());
    }

    @Test
    public void testOpenChest() {
        /**
         * How to check that the correct chest image is displayed 
         * 
         * 1. Run the program
         * 2. See that the chest is closed
         * 3. Move the player so it touches the chest
         * 4. See that the sparite of the chest is changed to on of an open chest
         */
    }

    // Test for create wand and remove wand
    // Test for removeOldWand?

    
}

