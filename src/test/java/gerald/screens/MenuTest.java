package gerald.screens;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.model.states.GameStateManager;
import gerald.model.states.screens.Menu;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;

public class MenuTest {
    private Menu menu;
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

        menu = new Menu(gsm, world, viewport, texture, layout, font);

        // test getting viewport
        assertEquals(viewport, menu.getViewport());
    }

    @Test
    public void disposeTest() {
        // when
        menu.dispose();
        // then no errors
    }

    @Test
    public void renderTest() {
        // given
        SpriteBatch sb = mock(SpriteBatch.class);
        doNothing().when(sb).draw(any(Texture.class), anyFloat(), anyFloat());
        // when
        menu.render(sb);
        // then no errors
        verify(sb).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    @Test
    public void pointInButtonTest() {
        // when
        boolean test = menu.pointInButton(1f, 1f, "settings");
        boolean test2 = menu.pointInButton(1f, 1f, "start");
        boolean test3 = menu.pointInButton(1f, 1f, "exit");

        // then
        assertTrue(test);
        assertTrue(test2);
        assertTrue(test3);
    }

    @Test
    public void pointNotInButtonTest() {
        // when
        boolean test = menu.pointInButton(200f, 10f, "settings");
        boolean test2 = menu.pointInButton(100f, 300f, "start");
        boolean test3 = menu.pointInButton(200f, 500f, "exit");

        // then
        assertFalse(test);
        assertFalse(test2);
        assertFalse(test3);
    }

    @Test
    public void updateTest(){
        // when
        menu.update(1);
        // then - no errors
    }

    @Test
    public void hoverSettingTest() throws Exception {
        // given
        boolean settingsHover = getHoverValues("settingsHover");

        // when
        menu.setHover("settings");

        // then
        boolean newSettingsHover = getHoverValues("settingsHover");
        assertNotEquals(newSettingsHover, settingsHover);
        assertTrue(newSettingsHover);
    }

    @Test
    public void hoverExitTest() throws Exception {
        // given
        boolean exitHover = getHoverValues("exitHover");

        // when
        menu.setHover("exit");

        // then
        boolean newExitHover = getHoverValues("exitHover");
        assertNotEquals(newExitHover, exitHover);
        assertTrue(newExitHover);
    }

    @Test
    public void hoverStartTest() throws Exception {
        // given
        boolean startHover = getHoverValues("startHover");

        // when
        menu.setHover("start");

        // then
        boolean newStartHover = getHoverValues("startHover");
        assertNotEquals(newStartHover, startHover);
        assertTrue(newStartHover);
    }

    @Test
    public void hoverDefaultTest() throws Exception {
        // given
        boolean startHover = getHoverValues("startHover");

        // when
        menu.setHover("default");

        // then - when default all hovers should be false
        boolean newStartHover = getHoverValues("startHover");
        assertEquals(newStartHover, startHover);
        assertFalse(newStartHover);
    }

    /** Get private hover values */
    private boolean getHoverValues(String name) throws Exception {
        Field hover = Menu.class.getDeclaredField(name);
        hover.setAccessible(true);
        return (boolean) hover.get(menu);
    }
}
