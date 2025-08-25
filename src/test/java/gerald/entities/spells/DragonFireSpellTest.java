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

import gerald.model.Constants;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;

public class DragonFireSpellTest {
    private BossDragon boss;
    private World world;
    private DragonFireSpell spell0;

    @BeforeEach
    public void setUp() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationAdapter() {
        };
        new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);

        this.world = new World(new Vector2(0, 0), false);
        this.boss = new BossDragon(world, 100, 100, 0, Constants.bossMaxHP);
        this.spell0 = new DragonFireSpell(boss, world, 0);
    }

    @Test
    public void dragonFireSpellSanityTest(){
        DragonFireSpell spell1 = new DragonFireSpell(boss, world, 1);
        DragonFireSpell spell2 = new DragonFireSpell(boss, world, 2);
        DragonFireSpell spell3 = new DragonFireSpell(boss, world, 3);
    
        assertEquals(1, spell1.getId());
        assertEquals(2, spell2.getId());
        assertEquals(3, spell3.getId());

        assertTrue(spell1.getId() < spell3.getId());

    }

    @Test
    public void testRightDragonFireSpell(){
        boss.setMoveRight();
        DragonFireSpell spell1 = new DragonFireSpell(boss, world, 1);

        spell1.update();
        assertEquals(88, spell1.getYPosAnimation()); //100-12
        assertEquals(50, spell1.getHeightAnimation());
        assertEquals(50, spell1.getWidthAnimation());

    }
   
    @Test
    public void testLeftDragonFireSpell(){
        boss.setMoveLeft();
        DragonFireSpell spell1 = new DragonFireSpell(boss, world, 1);

        spell1.update();
        assertEquals(88, spell1.getYPosAnimation());
        assertEquals(50, spell1.getHeightAnimation());
        assertEquals(50, spell1.getWidthAnimation());
    }

    @Test
    public void testDownDragonFireSpell(){
        boss.setMoveDown();
        DragonFireSpell spell1 = new DragonFireSpell(boss, world, 1);

        spell1.update();
        assertTrue((boss.getYPosAnimation()-spell1.getYPosAnimation()) < 5);
        assertEquals(50, spell1.getHeightAnimation());
        assertEquals(50, spell1.getWidthAnimation());

    }

    @Test
    public void testUpDragonFireSpell(){
        boss.setMoveUp();
        DragonFireSpell spell1 = new DragonFireSpell(boss, world, 1);

        spell1.update();
        assertTrue(boss.getYPosAnimation() + (boss.getHeightAnimation()/2) > spell1.getYPosAnimation());
        assertEquals(50, spell1.getHeightAnimation());
        assertEquals(50, spell1.getWidthAnimation());

    }

}
