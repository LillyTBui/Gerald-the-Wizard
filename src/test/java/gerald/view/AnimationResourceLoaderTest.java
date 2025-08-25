package gerald.view;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;

import gerald.view.animation.AnimationResourceLoader;

public class AnimationResourceLoaderTest {
    
    @BeforeAll
    static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationAdapter() {
        };
        new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);
    }

    @Test
    public void loadResourcesTest(){
        AnimationResourceLoader loader = new AnimationResourceLoader();
        // loading resources should be fine with headless application
        AnimationResourceLoader.loadResources();
    }

    @Test
    public void getSpriteSheetTest(){
        // with headless application sprite sheets should be something
        assertNotNull(AnimationResourceLoader.getPlayerSheet());
        assertNotNull(AnimationResourceLoader.getPlayerWandSheet());
        assertNotNull(AnimationResourceLoader.getDragonSheet());
        assertNotNull(AnimationResourceLoader.getBatSheet());
        assertNotNull(AnimationResourceLoader.getRatSheet());
        assertNotNull(AnimationResourceLoader.getSkeletonSheet());
        assertNotNull(AnimationResourceLoader.getFireSpellSheet());
        assertNotNull(AnimationResourceLoader.getLightningSpellSheet());
    }

    @Test
    public void disposeTest(){
        // disposing resources should be fine with headless application
        AnimationResourceLoader.dispose();
    }
}
