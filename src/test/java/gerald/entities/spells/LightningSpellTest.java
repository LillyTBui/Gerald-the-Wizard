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
import gerald.model.entities.spells.playerSpells.LightningSpell;

public class LightningSpellTest {
    private Player mockPlayer;
    private World world;
    private LightningSpell lightningSpell;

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
        this.lightningSpell = new LightningSpell(mockPlayer, world, 0);
    }

    @Test
    public void lightningSpellSanityTest(){
        LightningSpell lightningSpell1 = new LightningSpell(mockPlayer, world, 1);
        LightningSpell lightningSpell2 = new LightningSpell(mockPlayer, world, 2);
        LightningSpell lightningSpell3 = new LightningSpell(mockPlayer, world, 3);
    
        assertEquals(1, lightningSpell1.getId());
        assertEquals(2, lightningSpell2.getId());
        assertEquals(3, lightningSpell3.getId());

        assertTrue(lightningSpell1.getId() < lightningSpell3.getId());

    }

    @Test
    public void testRightLightningSpell(){
        mockPlayer.setMoveRight(true);
        LightningSpell lightningSpell2 = new LightningSpell(mockPlayer, world, 1);

        lightningSpell2.update();
        assertEquals(188, lightningSpell2.getYPosAnimation()); //200-12
        assertEquals(40, lightningSpell2.getAnimationHeight());
        assertEquals(20, lightningSpell2.getAnimationWidth());

    }
   
    public void testLeftLightningSpell(){
        mockPlayer.setMoveLeft(true);
        LightningSpell lightningSpell2 = new LightningSpell(mockPlayer, world, 1);

        lightningSpell2.update();
        assertEquals(200, lightningSpell2.getYPosAnimation());
        assertEquals(20, lightningSpell2.getAnimationHeight());
        assertEquals(30, lightningSpell2.getAnimationWidth());

    }

    public void testDownLightningSpell(){
        mockPlayer.setMoveDown(true);
        LightningSpell lightningSpell2 = new LightningSpell(mockPlayer, world, 1);

        lightningSpell2.update();
        assertTrue((mockPlayer.getYPosAnimation()-lightningSpell2.getYPosAnimation()) < 5);
        assertEquals(40, lightningSpell2.getAnimationHeight());
        assertEquals(20, lightningSpell2.getAnimationWidth());

    }

    public void testUpLightningSpell(){
        mockPlayer.setMoveUp(true);
        LightningSpell lightningSpell2 = new LightningSpell(mockPlayer, world, 1);

        lightningSpell2.update();
        assertTrue(mockPlayer.getYPosAnimation() > lightningSpell2.getYPosAnimation());
        assertEquals(40, lightningSpell2.getAnimationHeight());
        assertEquals(20, lightningSpell2.getAnimationWidth());

    }



}
