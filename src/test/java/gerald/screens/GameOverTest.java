package gerald.screens;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.model.states.GameStateManager;
import gerald.model.states.screens.GameOver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;

public class GameOverTest {
    private GameOver screen;
    private FitViewport viewport;

    @BeforeEach
    public void setUp() throws Exception {
        // mock
        GameStateManager gsm = mock(GameStateManager.class);
        World world = new World(new Vector2(0, 0), false);
        viewport = mock(FitViewport.class);
        when(viewport.getWorldWidth()).thenReturn(100f);
        when(viewport.getWorldHeight()).thenReturn(100f);

        Texture texture = mock(Texture.class);
        GlyphLayout layout = mock(GlyphLayout.class);
        BitmapFont font = mock(BitmapFont.class);
        BitmapFontData mockFontData = mock(BitmapFontData.class);
        when(font.getData()).thenReturn(mockFontData);

        screen = new GameOver(gsm, world, viewport, texture, layout, font);

        // test getting viewport
        assertEquals(viewport, screen.getViewport());
    }

    @Test
    public void renderTest() {
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        doNothing().when(sb).draw(any(Texture.class), anyFloat(), anyFloat());
        // when
        screen.render(sb);
        // then no errors
    }

    @Test
    public void updateTest(){
        // when
        screen.update(1);
        // then - no errors
    }

    @Test
    public void disposeTest() {
        // when
        screen.dispose();
        // then no errors
    }
    
    @Test
    public void pointInButtonTest() {
        // when
        boolean test2 = screen.pointInButton(0, 0);
        // then
        assertTrue(test2);
    }

    @Test
    public void pointNotInButton() {
        // when
        boolean test1 = screen.pointInButton(100, 300);
        // then
        assertFalse(test1);
    }

    @Test
    public void hoverTest() throws Exception {
        // given
        Field isHovering = GameOver.class.getDeclaredField("isHovering");
        isHovering.setAccessible(true);
        boolean hover = (boolean) isHovering.get(screen);
        // then - should be false from start
        assertFalse(hover);

        // when
        screen.setHover(true);
        // then - should be set to true
        hover = (boolean) isHovering.get(screen);
        assertTrue(hover);
    }
}
