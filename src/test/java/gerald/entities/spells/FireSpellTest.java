package gerald.entities.spells;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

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

import gerald.model.entities.player.Player;
import gerald.model.entities.spells.playerSpells.FireSpell;

public class FireSpellTest {
    private Player mockPlayer;
    private World world;
    private FireSpell spell0;

    @BeforeEach
    public void setUp() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationAdapter() {
        };
        new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);

        this.world = new World(new Vector2(0, 0), false);
        this.mockPlayer = new Player(world, 250, 200, 0, 100);
        this.spell0 = new FireSpell(mockPlayer, world, 0);
    }

    @Test
    public void fireSpellSanityTest(){
        FireSpell spell1 = new FireSpell(mockPlayer, world, 1);
        FireSpell spell2 = new FireSpell(mockPlayer, world, 2);
        FireSpell spell3 = new FireSpell(mockPlayer, world, 3);
    
        assertEquals(1, spell1.getId());
        assertEquals(2, spell2.getId());
        assertEquals(3, spell3.getId());

        assertTrue(spell1.getId() < spell3.getId());

    }

    @Test
    public void testRightFireSpell(){
        mockPlayer.setMoveRight(true);
        FireSpell spell1 = new FireSpell(mockPlayer, world, 1);

        spell1.update();
        assertEquals(240, spell1.getXPosAnimation()); //200+40
        assertEquals(15, spell1.getHeightAnimation());
        assertEquals(15, spell1.getWidthAnimation());

    }
   
    @Test
    public void testLeftFireSpell(){
        mockPlayer.setMoveLeft(true);
        FireSpell spell1 = new FireSpell(mockPlayer, world, 1);

        spell1.update();
        assertEquals(240, spell1.getXPosAnimation());
        assertEquals(15, spell1.getHeightAnimation());
        assertEquals(15, spell1.getWidthAnimation());
    }

    @Test
    public void testDownFireSpell(){
        mockPlayer.setMoveDown(true);
        FireSpell spell1 = new FireSpell(mockPlayer, world, 1);

        spell1.update();
        assertTrue((mockPlayer.getYPosAnimation()-spell1.getYPosAnimation()) < 5);
        assertEquals(15, spell1.getHeightAnimation());
        assertEquals(15, spell1.getWidthAnimation());

    }

    @Test
    public void testUpFireSpell(){
        mockPlayer.setMoveUp(true);
        FireSpell spell1 = new FireSpell(mockPlayer, world, 1);

        spell1.update();
        assertTrue(mockPlayer.getYPosAnimation() + (mockPlayer.getHeightAnimation()/2) > spell1.getYPosAnimation());
        assertEquals(15, spell1.getHeightAnimation());
        assertEquals(15, spell1.getWidthAnimation());

    }
}
