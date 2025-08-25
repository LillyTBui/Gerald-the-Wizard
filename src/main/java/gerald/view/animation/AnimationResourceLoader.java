package gerald.view.animation;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;

import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.enemies.Rat;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;

/**
 * Class responsible for loading all resources connected to {@link IAnimation}
 * animations.
 */
public class AnimationResourceLoader {
    private static Texture playerSheet;
    private static Texture playerWandSheet;
    private static Texture dragonSheet;
    private static Texture batSheet;
    private static Texture ratSheet;
    private static Texture skeletonSheet;

    private static Texture fireSpellSheet;
    private static Texture lightningSpellSheet;

    /** Loads all resources used */
    public static void loadResources() {
        playerSheet = new Texture(Gdx.files.internal("entities/player/wizard.png"));
        playerWandSheet = new Texture(Gdx.files.internal("entities/player/wizard_wand.png"));
        dragonSheet = new Texture(Gdx.files.internal("entities/enemies/flying_dragon.png"));
        batSheet = new Texture(Gdx.files.internal("entities/enemies/bat.png"));
        ratSheet = new Texture(Gdx.files.internal("entities/enemies/rat.png"));
        skeletonSheet = new Texture(Gdx.files.internal("entities/enemies/warrior_skeleton.png"));
        fireSpellSheet = new Texture(Gdx.files.internal("spells/fire.png"));
        lightningSpellSheet = new Texture(Gdx.files.internal("spells/shock.png"));
    }

    /** Returns the {@link Player} sheet without wand. */
    public static Texture getPlayerSheet() {
        return playerSheet;
    }

    /** Returns the {@link Player} sheet with wand. */
    public static Texture getPlayerWandSheet() {
        return playerWandSheet;
    }

    /** Returns the {@link BossDragon} sprite sheet. */
    public static Texture getDragonSheet() {
        return dragonSheet;
    }

    /** Returns the {@link Bat} sprite sheet. */
    public static Texture getBatSheet() {
        return batSheet;
    }

    /** Returns the {@link Rat} sprite sheet. */
    public static Texture getRatSheet() {
        return ratSheet;
    }

    /** Returns the {@link Skeleton} sprite sheet. */
    public static Texture getSkeletonSheet() {
        return skeletonSheet;
    }

    /** Returns the {@link DragonFireSpell} sprite sheet. */
    public static Texture getFireSpellSheet(){
        return fireSpellSheet;
    }

    /** Returns the {@link LightningSpell} sprite sheet. */
    public static Texture getLightningSpellSheet() {
        return lightningSpellSheet;
    }

    /** Disposes all resources used. */
    public static void dispose() {
        playerSheet.dispose();
        playerWandSheet.dispose();
        dragonSheet.dispose();
        batSheet.dispose();
        ratSheet.dispose();
        skeletonSheet.dispose();
        fireSpellSheet.dispose();
    }
}
