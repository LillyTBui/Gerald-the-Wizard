package gerald.view.animation;

/**
 * This interface defines all methods needed to draw animations of spells.
 */
public interface IAnimationSpell extends IAnimation {
    /** Gets the x origin needed to draw the animation */
    public float getOriginX();

    /** Gets the y origin needed to draw the animation */
    public float getOriginY();

    /** Gets the rotation needed to draw the animation */
    public float getRotationAnimation();

    /** Gets the scale needed to draw the animation */
    public float getScaleAnimation();
}
