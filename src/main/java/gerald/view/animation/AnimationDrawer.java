package gerald.view.animation;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Class responsible for drawing the animations.
 */
public class AnimationDrawer {
    private static Map<IAnimation, Float> animationStateTimes = new HashMap<>();

    /**
     * Draws the correct animation.
     * 
     * @param sb        - sprite batch
     * @param animation - to be drawn
     */
    public static void drawAnimation(SpriteBatch sb, IAnimation animation, float deltaTime) {
        TextureRegion currentFrame = getCurrentFrame(animation);

        sb.draw(currentFrame, animation.getXPosAnimation(), animation.getYPosAnimation(),
                animation.getWidthAnimation(),
                animation.getHeightAnimation());

        // update statetime for this animation
        updateStateTime(animation, deltaTime);
    }

    /**
     * Draws the correct spell animation.
     * 
     * @param sb        - sprite batch
     * @param animation - spell to be drawn
     */
    public static void drawAnimation(SpriteBatch sb, IAnimationSpell animation, float deltaTime) {
        TextureRegion currentFrame = getCurrentFrame(animation);

        sb.draw(currentFrame, animation.getXPosAnimation(), animation.getYPosAnimation(),
                animation.getOriginX(),
                animation.getOriginY(),
                animation.getWidthAnimation(),
                animation.getHeightAnimation(),
                animation.getScaleAnimation(),
                animation.getScaleAnimation(),
                animation.getRotationAnimation());

        // update statetime for this animation
        updateStateTime(animation, deltaTime);
    }

    /**
     * Gets the correct frame of the animation to be drawn based on movement.
     * 
     * @param animation - to be drawn
     * @return TextureRegion frame
     */
    private static TextureRegion getCurrentFrame(IAnimation animation) {
        float stateTime = animationStateTimes.getOrDefault(animation, 0f);

        if (animation.getAnimationMovement().equals(Direction.IDLE)) {
            return AnimationManager.getIdle(animation.getSpriteSheet());
        } else {
            Animation<TextureRegion> animationTexture = AnimationManager.getAnimation(animation.getSpriteSheet(),
                    animation.getAnimationMovement());

            boolean loopAnimation = !animation.isIdle();

            return animationTexture.getKeyFrame(stateTime, loopAnimation);
        }
    }

    /**
     * Updates the state time for the given animation.
     * 
     * @param animation
     */
    private static void updateStateTime(IAnimation animation, float deltaTime) {
        float currentStateTime = animationStateTimes.getOrDefault(animation, 0f);
        currentStateTime += deltaTime;
        animationStateTimes.put(animation, currentStateTime);
    }
}
