package gerald.view.animation;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/** Class responsible for creating and managing all the animations. */
public class AnimationManager {
    private static Map<Texture, Map<Direction, Animation<TextureRegion>>> animationsMap = new HashMap<>();
    private static Map<Texture, TextureRegion> idleMap = new HashMap<>();

    /** Initializes all animations for each {@link IAnimation}. */
    public static void initializeAnimations() {
        // entities
        addAnimation(AnimationResourceLoader.getPlayerSheet(), 3, 4, 0, 2, 1, 3, 0.3f);
        addAnimation(AnimationResourceLoader.getPlayerWandSheet(), 3, 4, 0, 2, 1, 3, 0.3f);
        addAnimation(AnimationResourceLoader.getDragonSheet(), 3, 4, 0, 2, 1, 3, 0.3f);
        addAnimation(AnimationResourceLoader.getBatSheet(), 4, 4, 2, 0, 1, 3, 0.3f);
        addAnimation(AnimationResourceLoader.getRatSheet(), 3, 4, 2, 0, 1, 3, 0.3f);
        addAnimation(AnimationResourceLoader.getSkeletonSheet(), 3, 4, 0, 2, 1, 3, 0.3f);
        // spells
        addAnimation(AnimationResourceLoader.getLightningSpellSheet(), 4, 8, 6, 2, 4, 0, 0.2f);
        addAnimationSpell(AnimationResourceLoader.getFireSpellSheet(), 5, 7, 0, 0.2f);
    }

    /**
     * Creates animation for given spriteSheet and puts them in either the
     * animationsMap for movements or the idleMap for default textureRegion.
     * 
     * @param spriteSheet   - of the {@link IAnimation}
     * @param frameCols     - cols of the spritesheet
     * @param frameRows     - rows of the spritesheet
     * @param upIndex       - index for upFrames
     * @param downIndex     - index for downFrames
     * @param rightIndex    - index for rightFrames
     * @param leftIndex     - index for leftFrames
     * @param frameDuration - duration of animation
     */
    public static void addAnimation(Texture spriteSheet, int frameCols, int frameRows, int upIndex, int downIndex,
            int rightIndex, int leftIndex, float frameDuration) {
        TextureRegion[][] tmp = TextureRegion.split(spriteSheet,
                spriteSheet.getWidth() / frameCols,
                spriteSheet.getHeight() / frameRows);

        TextureRegion[] upFrames = tmp[upIndex];
        TextureRegion[] downFrames = tmp[downIndex];
        TextureRegion[] rightFrames = tmp[rightIndex];
        TextureRegion[] leftFrames = tmp[leftIndex];
        TextureRegion idleFrame = tmp[2][1];

        // create animation
        Animation<TextureRegion> upAnimation = new Animation<>(frameDuration, upFrames);
        Animation<TextureRegion> downAnimation = new Animation<>(frameDuration, downFrames);
        Animation<TextureRegion> rightAnimation = new Animation<>(frameDuration, rightFrames);
        Animation<TextureRegion> leftAnimation = new Animation<>(frameDuration, leftFrames);

        // create map for directions and their animation texture
        Map<Direction, Animation<TextureRegion>> directionMap = new HashMap<>();
        directionMap.put(Direction.UP, upAnimation);
        directionMap.put(Direction.DOWN, downAnimation);
        directionMap.put(Direction.RIGHT, rightAnimation);
        directionMap.put(Direction.LEFT, leftAnimation);

        // update animationMap and idleMap
        animationsMap.put(spriteSheet, directionMap);
        idleMap.put(spriteSheet, idleFrame);
    }

    /**
     * Creates spell animation for given spriteSheet and puts them in either the
     * animationsMap for movements or the idleMap for default textureRegion.
     * 
     * @param spriteSheet   - of the {@link IAnimationSpell}
     * @param frameCols     - cols of the spritesheet
     * @param frameRows     - rows of the spritesheet
     * @param spellCol      - index for the frame
     * @param frameDuration - duration of animation
     */
    public static void addAnimationSpell(Texture spriteSheet, int frameCols, int frameRows, int spellCol,
            float frameDuration) {
        TextureRegion[][] tmp = TextureRegion.split(spriteSheet,
                spriteSheet.getWidth() / frameCols,
                spriteSheet.getHeight() / frameRows);

        // create texture region for each movement
        TextureRegion[] shoot = tmp[spellCol];
        TextureRegion idleFrame = tmp[2][1];

        // create animation
        Animation<TextureRegion> upAnimation = new Animation<>(frameDuration, shoot);
        Animation<TextureRegion> downAnimation = new Animation<>(frameDuration, shoot);
        Animation<TextureRegion> rightAnimation = new Animation<>(frameDuration, shoot);
        Animation<TextureRegion> leftAnimation = new Animation<>(frameDuration, shoot);

        // create map for directions and their animation texture
        Map<Direction, Animation<TextureRegion>> directionMap = new HashMap<>();
        directionMap.put(Direction.UP, upAnimation);
        directionMap.put(Direction.DOWN, downAnimation);
        directionMap.put(Direction.RIGHT, rightAnimation);
        directionMap.put(Direction.LEFT, leftAnimation);

        // update animationMap and idleMap
        animationsMap.put(spriteSheet, directionMap);
        idleMap.put(spriteSheet, idleFrame);
    }

    /**
     * Gets the correct animation based on sprite sheet and direction.
     * 
     * @param spriteSheet
     * @param direction
     * @return Animation<TextureRegion>
     */
    public static Animation<TextureRegion> getAnimation(Texture spriteSheet, Direction direction) {
        return animationsMap.get(spriteSheet).get(direction);
    }

    /**
     * Gets the idle texture based on sprite sheet.
     * 
     * @param spriteSheet
     * @return
     */
    public static TextureRegion getIdle(Texture spriteSheet) {
        return idleMap.get(spriteSheet);
    }
}
