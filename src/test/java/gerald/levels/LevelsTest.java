package gerald.levels;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Door;
import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.player.Player;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.CellPosition;
import gerald.model.states.Tilemaps.GameMap;
import gerald.model.states.levels.LEVELS;
import gerald.model.states.levels.LVL1;
import gerald.model.states.levels.LVL2;
import gerald.model.states.levels.Tutorial;

import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

public class LevelsTest {
    private World world = new World(new Vector2(0, 0), false);
    private GameStateManager gsm = new GameStateManager();
    private LEVELS lvl1;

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
        Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);

        /*HeadlessApplicationConfiguration config2 = new HeadlessApplicationConfiguration();
        HeadlessNativesLoader.load();
        MockGraphics mockGraphics = new MockGraphics();
        Gdx.graphics = mockGraphics;
        HeadlessNet headlessNet = new HeadlessNet(config2);
        Gdx.net = headlessNet;
        HeadlessFiles headlessFiles = new HeadlessFiles();
        Gdx.files = headlessFiles;*/
            
    }
    

    @BeforeEach
    public void testLevels(){
        gsm.push(lvl1);
        this.world = new World(new Vector2(0, 0), false);
        GameMap map = mock(GameMap.class);

        this.lvl1 = new LVL1(gsm, this.world, map);
    }

    @Test
    public void sanityTestDoor() {
        Door door = new Door(world, 250, 200, 0);

        assertEquals(250, door.getXPosition());
        assertEquals(200, door.getYPosition());
    }

    @Test
    public void testDoorOpen() {
        Door door = new Door(world, 250, 200, 0);

        assertEquals(door.isOpen(), false);

        door.openDoor();

        assertEquals(door.isOpen(), true);

    }

    @Test
    public void lvlSwitch(){
        // given
        Door door = lvl1.getDoor();

        // then - check that we are in the correct gameState (LVL1)
        assertEquals(GameState.state, GameState.LVL1);
        // then - door should be closed
        assertFalse(door.isOpen());

        // when - we change the door to be open
        door.openDoor();
        // then
        assertTrue(door.isOpen());

        // when - call change level
        lvl1.changeLevel(new LVL2(gsm, this.world, true));

        // then - check that game state changed to LVL2
        assertEquals(GameState.state, GameState.LVL2);
    }



    @Test
    public void testGetLists() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        
        assertNotNull(tutorial.getEnemyList());
        assertEquals(tutorial.getEnemyMap().values(), tutorial.getEnemyList());

        assertNotNull(tutorial.getPotionList());
        assertEquals(tutorial.getPotionMap().values(), tutorial.getPotionList());

        assertNotNull(tutorial.getMessageList());
    }

    @Test
    public void testGetMapAndCam() {
        gsm.push(lvl1);
        this.world = new World(new Vector2(0, 0), false);

        assertNotNull(lvl1.getMap());
        assertNotNull(lvl1.getCamera());
    }

    @Test
    public void testCreateAndRemoveSpell() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        assertTrue(tutorial.getSpells().isEmpty());
        tutorial.createSpell(0);
        assertEquals(1, tutorial.getSpells().size());
        tutorial.removeSpell(1);
        tutorial.removeOldSpells();
        assertTrue(tutorial.getSpells().isEmpty());
    }

    @Test
    public void testCreateAndRemoveEnemySpell() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        BossDragon boss = new BossDragon(world, 100, 100, 0, Constants.bossMaxHP);

        assertTrue(tutorial.getSpells().isEmpty());
        tutorial.createEnemySpell(0, boss);
        assertEquals(1, tutorial.getSpells().size());
        tutorial.removeSpell(1);
        tutorial.removeOldSpells();
        assertTrue(tutorial.getSpells().isEmpty());
    }

    // Test for removeOldSpells?

    @Test
    public void testAddDamageEnemyBat() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        int batID = 0;
        Bat bat = new Bat(world, 250, 200, batID, 100);
        tutorial.getEnemyMap().put(0, bat);

        tutorial.addDamageEnemy(batID, true);
        assertTrue(70 <= bat.getHealth() && bat.getHealth() <= 90);
    }

    @Test 
    public void testAddDamageEnemyKilledBoss() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        int id = 0;
        BossDragon boss = new BossDragon(world, 100, 100, id, 10);
        tutorial.getEnemyMap().put(id, boss);

        tutorial.addDamageEnemy(id, true);
        assertTrue(tutorial.getKilledBoss());
    }

    @Test
    public void testRemoveEnemyBat() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        int batID = 0;
        Bat bat = new Bat(world, 250, 200, batID, 100);
        tutorial.getEnemyMap().put(0, bat);

        assertEquals(tutorial.getEnemyMap().get(batID), bat); // bat er lagt til i mapOfEnemies
        assertTrue(!bat.getRemove());
        tutorial.removeEnemy(batID); // henter ut enemy basert på ID og setter shouldRemove = true
        tutorial.removeOldEnemy();
        assertTrue(bat.getRemove());
    }

    @Test
    public void testAddDamagePlayer() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        int batID = 0;
        Bat bat = new Bat(world, 250, 200, batID, 100);
        tutorial.getEnemyMap().put(0, bat);

        Player player = new Player(world, 100, 100, 0, 100);

        assertEquals(100, player.getHealth());
        tutorial.addDamagePlayer(player, bat);
        assertEquals((100-bat.getDamage()), player.getHealth());
    }

    /*@Test
    public void testTilesPosListsNotEmpty() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        assertTrue(!tutorial.getEnemyTilesPosList().isEmpty());
        assertTrue(!tutorial.getPotionTilesPosList().isEmpty());
    }*/

    @Test
    public void testSpawnEnemies() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        List<CellPosition> list = Arrays.asList(new CellPosition(0, 0), new CellPosition(1, 1), new CellPosition(3, 3));

        assertTrue(tutorial.getEnemyList().isEmpty());
        tutorial.spawnEnemies(list);
        assertEquals(3, tutorial.getEnemyList().size());
    }

    @Test
    public void testSpawnPotions() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);
        List<CellPosition> list = Arrays.asList(new CellPosition(0, 0), new CellPosition(1, 1), new CellPosition(3, 3));

        assertTrue(tutorial.getPotionList().isEmpty());
        tutorial.spawnPotions(list);
        assertEquals(3, tutorial.getPotionList().size());
    }

    @Test
    public void testRemovePotion() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        int id = 0;
        HealthPotion potion = new HealthPotion(world, 100, 100, id);
        tutorial.getPotionMap().put(id, potion);

        assertEquals(1, tutorial.getPotionList().size());
        tutorial.removePotion(id);
        assertTrue(tutorial.getPotionMap().get(id).getRemove());
    }

    @Test
    public void testGetIsTouchingPotion() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        Tutorial tutorial = new Tutorial(gsm, world, true);

        int id = 0;
        HealthPotion potion = new HealthPotion(world, 100, 100, id);
        tutorial.getPotionMap().put(id, potion);

        assertFalse(tutorial.getIsTouchingPotion());
        tutorial.setPickUpPotion(true);
        assertTrue(tutorial.getIsTouchingPotion());
    }

}
