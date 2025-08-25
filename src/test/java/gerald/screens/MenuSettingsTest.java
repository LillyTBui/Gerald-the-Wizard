package gerald.screens;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.reflect.Field;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.model.states.GameStateManager;
import gerald.model.states.screens.Menu;
import gerald.model.states.screens.MenuSettings;

public class MenuSettingsTest {
    private MenuSettings menuSettings;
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

        menuSettings = new MenuSettings(gsm, world, viewport, texture, layout, font);

        // test getting viewport
        assertEquals(viewport, menuSettings.getViewport());
    }

    @Test
    public void disposeTest() {
        // when
        menuSettings.dispose();
        // then no errors
    }

    @Test
    public void pointInButtonTest() {
        // when
        boolean test = menuSettings.pointInButton(1f, 1f, "left");
        boolean test2 = menuSettings.pointInButton(1f, 1f, "right");
        boolean test3 = menuSettings.pointInButton(1f, 1f, "menu");

        // then
        assertTrue(test);
        assertTrue(test2);
        assertTrue(test3);
    }

    @Test
    public void pointNotInButtonTest() {
        // when
        boolean test = menuSettings.pointInButton(200f, 10f, "left");
        boolean test2 = menuSettings.pointInButton(100f, 300f, "right");
        boolean test3 = menuSettings.pointInButton(200f, 500f, "menu");

        // then
        assertFalse(test);
        assertFalse(test2);
        assertFalse(test3);
    }

    @Test
    public void updateTest(){
        // when
        menuSettings.update(1);
        // then - no errors
    }

    @Test
    public void hoverSettingTest() throws Exception {
        // given
        boolean settingsHover = getHoverValues("leftSettingsHover");

        // when
        menuSettings.setHover("left");

        // then
        boolean newSettingsHover = getHoverValues("leftSettingsHover");
        assertNotEquals(newSettingsHover, settingsHover);
        assertTrue(newSettingsHover);
    }

    @Test
    public void hoverExitTest() throws Exception {
        // given
        boolean exitHover = getHoverValues("rightSettingsHover");

        // when
        menuSettings.setHover("right");

        // then
        boolean newExitHover = getHoverValues("rightSettingsHover");
        assertNotEquals(newExitHover, exitHover);
        assertTrue(newExitHover);
    }

    @Test
    public void hoverStartTest() throws Exception {
        // given
        boolean startHover = getHoverValues("menuHover");

        // when
        menuSettings.setHover("menu");

        // then
        boolean newStartHover = getHoverValues("menuHover");
        assertNotEquals(newStartHover, startHover);
        assertTrue(newStartHover);
    }


     /** Get private hover values */
    private boolean getHoverValues(String name) throws Exception {
        java.lang.reflect.Field hover = MenuSettings.class.getDeclaredField(name);
        hover.setAccessible(true);
        return (boolean) hover.get(menuSettings);
    }




}
