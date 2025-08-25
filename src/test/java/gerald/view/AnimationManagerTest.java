package gerald.view;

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
import gerald.view.animation.AnimationManager;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class AnimationManagerTest {
    private Texture mockTexture;
    private AnimationManager manager;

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
    public void setUp() {
        manager = new AnimationManager();
        // given - mock texture
        mockTexture = mock(Texture.class);
        // mock texture properties
        when(mockTexture.getWidth()).thenReturn(100);
        when(mockTexture.getHeight()).thenReturn(100);
    }

    @Test
    public void initializeAnimations() {
        // when loading resources and initialize animations there should be no error
        AnimationResourceLoader.loadResources();
        AnimationManager.initializeAnimations();
    }

    @Test
    public void addAnimationTest() {
        // when
        AnimationManager.addAnimation(mockTexture, 4, 4, 1, 2, 3, 3, 0.3f);

        // then - animationMap and idleMap should be updated
        assertNotNull(AnimationManager.getAnimation(mockTexture, Direction.DOWN));
        assertNotNull(AnimationManager.getIdle(mockTexture));
    }

    @Test
    public void addAnimationSpellTest() {
        // when
        AnimationManager.addAnimationSpell(mockTexture, 3, 3, 0, 0.2f);
        // then - animationMap and idleMap should be updated
        assertNotNull(AnimationManager.getAnimation(mockTexture, Direction.DOWN));
        assertNotNull(AnimationManager.getIdle(mockTexture));
    }
}
