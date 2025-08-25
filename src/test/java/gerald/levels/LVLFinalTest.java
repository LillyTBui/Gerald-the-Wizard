package gerald.levels;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.pickup.Book;
import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;
import gerald.model.states.GameStateManager;
import gerald.model.states.levels.LVLFinal;
import gerald.model.states.levels.Tutorial;


public class LVLFinalTest {
    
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
    public void testAddDamagePlayer2() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        LVLFinal lvl = new LVLFinal(gsm, world, true);
        BossDragon boss = new BossDragon(world, 100, 100, 0, Constants.bossMaxHP);
        Player player = new Player(world, 100, 100, 0, Constants.playerMaxHP);

        assertTrue(lvl.getSpells().isEmpty());
        lvl.createEnemySpell(0, boss);
        assertEquals(1, lvl.getSpells().size());

        assertEquals(100, player.getHealth());
        lvl.addDamagePlayer2(player, (DragonFireSpell) lvl.getSpell(1));
        assertEquals(70, player.getHealth());
    }


    @Test
    public void testCreateAndRemoveBook() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        LVLFinal lvl = new LVLFinal(gsm, world, true);

        assertTrue(lvl.getBookList().isEmpty());
        lvl.createBook();
        assertEquals(1, lvl.getBookList().size());
        assertTrue(!lvl.getBook(0).getRemove());
        lvl.removeBook(0);
        assertTrue(lvl.getBook(0).getRemove());
        lvl.removeOldBook();
        assertNull(lvl.getBook(0));
    }

    @Test
    public void testGetIsTouchingBook() {
        GameStateManager gsm = new GameStateManager();
        World world = new World(new Vector2(0, 0), false);
        LVLFinal lvl = new LVLFinal(gsm, world, true);

        Book book = new Book(world, 100, 100);
        lvl.getBookMap().put(0, book);

        assertFalse(lvl.getIsTouchingBook());
        lvl.setPickUpBook(true);
        assertTrue(lvl.getIsTouchingBook());
    }


}
