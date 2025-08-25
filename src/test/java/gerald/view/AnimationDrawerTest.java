package gerald.view;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import gerald.view.animation.AnimationDrawer;
import gerald.view.animation.AnimationManager;
import gerald.view.animation.Direction;
import gerald.view.animation.IAnimation;
import gerald.view.animation.IAnimationSpell;

public class AnimationDrawerTest {
    private Texture mockTexture;
    private AnimationDrawer drawer;
    private SpriteBatch sb;
    private IAnimation iAnimation;

    @BeforeEach
    public void setUp() {
        drawer = new AnimationDrawer();
        // given - mock texture
        mockTexture = mock(Texture.class);
        sb = mock(SpriteBatch.class);
        iAnimation = mock(IAnimation.class);
        // mock texture properties
        when(mockTexture.getWidth()).thenReturn(100);
        when(mockTexture.getHeight()).thenReturn(100);
        
        when(iAnimation.getAnimationMovement()).thenReturn(Direction.DOWN);
        when(iAnimation.getSpriteSheet()).thenReturn(mockTexture);
        when(iAnimation.isIdle()).thenReturn(true);
    }

    @Test
    public void drawAnimationMoveTest(){
        // when
        AnimationManager.addAnimation(mockTexture, 4, 4, 1, 2, 3, 3, 0.3f);
        AnimationDrawer.drawAnimation(sb, iAnimation, 2f);
        // then - no errors
    }

    @Test
    public void drawAnimationIdleTest() {
        // given
        when(iAnimation.getAnimationMovement()).thenReturn(Direction.IDLE);
        // when
        AnimationManager.addAnimation(mockTexture, 4, 4, 1, 2, 3, 3, 0.3f);
        AnimationDrawer.drawAnimation(sb, iAnimation, 2f);
        // then - no errors
    }

    @Test
    public void drawAnimationSpell(){
        // given
        IAnimationSpell animationSpell = mock(IAnimationSpell.class);
        when(animationSpell.getAnimationMovement()).thenReturn(Direction.DOWN);
        when(animationSpell.getSpriteSheet()).thenReturn(mockTexture);
        when(animationSpell.isIdle()).thenReturn(true);
        // when
        AnimationManager.addAnimation(mockTexture, 4, 4, 1, 2, 3, 3, 0.3f);
        AnimationDrawer.drawAnimation(sb, animationSpell, 0);
        // then - no errors
    }

}

