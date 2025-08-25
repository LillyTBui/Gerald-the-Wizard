package gerald.view.animation;

import com.badlogic.gdx.graphics.Texture;

/** This interface defines all methods needed to draw animations of {@link LivingEntity}. */
public interface IAnimation {
    /** Gets direction used to get the correct frame of animation. */
    Direction getAnimationMovement();

    /** Gets x position used to draw the animation */
    int getXPosAnimation();

    /** Gets y position used to draw the animation */
    int getYPosAnimation();

    /** Gets width position used to draw the animation */
    int getWidthAnimation();

    /** Gets height position used to draw the animation */
    int getHeightAnimation();

    /** Used to set the loopAnimation to true or false  */
    boolean isIdle();

    /** Get sprite sheet used for the animation */
    Texture getSpriteSheet();
}