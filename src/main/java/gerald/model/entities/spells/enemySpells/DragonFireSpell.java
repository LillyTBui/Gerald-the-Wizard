package gerald.model.entities.spells.enemySpells;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.spells.Spell;
import gerald.utils.CreateBody;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;
import gerald.view.animation.IAnimationSpell;

public class DragonFireSpell extends Spell implements IAnimationSpell {
    private Body bSpell;
    private boolean shouldRemove = false;
    private Direction direction = Direction.IDLE;

    private int animationWidth;
    private int animationHeight;
    private int animationXPos;
    private int animationYPos;
    private float animationRotation;
    private float animationScale;
    private float animationOriginX;
    private float animationOriginY;

    int damage;

    public DragonFireSpell(Enemy boss, World world, int id) {
        super(boss.getBody().getPosition().x * Constants.PPM, boss.getBody().getPosition().y * Constants.PPM, id);

        if (!(boss instanceof BossDragon)) {
            throw new IllegalArgumentException("This spell is reserved for the boss only!");
        }

        float spellX = boss.getBody().getPosition().x * Constants.PPM;
        float spellY = boss.getBody().getPosition().y * Constants.PPM;

        this.damage = 30;

        // create body of the spell for collision
        this.bSpell = CreateBody.createBox(world, this, (int) spellX, (int) spellY, 8, 10, false,
                (short) Constants.BIT_SPELL, (short) (Constants.BIT_PLAYER | Constants.BIT_WALL));

        this.direction = boss.getAnimationMovement();
        initializeAnimationValues(direction);
    }

    /**
     * Continuously shoot the spell based on boss' direction.
     */
    public void update() {
        int horizontalForce = 0;
        int verticalForce = 0;

        if (this.direction.equals(Direction.LEFT)) {
            horizontalForce -= 200 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.RIGHT)) {
            horizontalForce += 200 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.UP)) {
            verticalForce += 200 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.DOWN)) {
            verticalForce -= 200 * Gdx.graphics.getDeltaTime();
        }

        this.bSpell.setLinearVelocity(horizontalForce, verticalForce);
    }

    /**
     * Initializes the needed values to drawn the animation based on given
     * direction.
     * 
     * @param direction
     */
    private void initializeAnimationValues(Direction direction) {
        this.animationXPos = (int) (this.bSpell.getPosition().x * Constants.PPM) - 25;
        this.animationYPos = (int) (this.bSpell.getPosition().y * Constants.PPM) - 12;

        this.animationWidth = 50;
        this.animationHeight = 50;
        this.animationRotation = 90;
        this.animationScale = 1;
        this.animationOriginX = this.animationWidth / 2;
        this.animationOriginY = this.animationHeight / 2;

        if (this.direction.equals(Direction.LEFT)) {
            this.animationXPos += 14;
            this.animationYPos -= 12;
            this.animationRotation *= 3;
        } else if (this.direction.equals(Direction.RIGHT)) {
            this.animationXPos -= 14;
            this.animationYPos -= 12;
        } else if (this.direction.equals(Direction.UP)) {
            this.animationYPos -= 25;
            this.animationRotation *= 2;
        } else if (this.direction.equals(Direction.DOWN) || this.direction.equals(Direction.IDLE)) {
            this.animationOriginX = 0;
            this.animationOriginY = 0;
            this.animationRotation = 0;
        }
    }

    /**
     * Sets the value of wether the spell should be removed to true
     */
    public void remove() {
        this.shouldRemove = true;
    }

    /**
     * Gets the boolan value of wether the spell should be removed
     */
    public boolean getRemove() {
        return this.shouldRemove;
    }

    /**
     * Gets the body of the spell
     */
    public Body getBody() {
        return this.bSpell;
    }

    /**
     * Gets the damage of the spell
     * @return
     */
    public int getDamage() {
        return this.damage;
    }

    @Override
    public Direction getAnimationMovement() {
        return this.direction;
    }

    @Override
    public int getXPosAnimation() {
        initializeAnimationValues(direction);
        return this.animationXPos;
    }

    @Override
    public int getYPosAnimation() {
        initializeAnimationValues(direction);
        return this.animationYPos;
    }

    @Override
    public int getWidthAnimation() {
        return this.animationWidth;
    }

    @Override
    public int getHeightAnimation() {
        return this.animationHeight;
    }

    @Override
    public boolean isIdle() {
        return false;
    }

    @Override
    public Texture getSpriteSheet() {
        return AnimationResourceLoader.getFireSpellSheet();
    }

    public float getRotationAnimation() {
        return this.animationRotation;
    }

    public float getScaleAnimation() {
        return this.animationScale;
    }

    @Override
    public float getOriginX() {
        return this.animationOriginX;
    }

    @Override
    public float getOriginY() {
        return this.animationOriginY;
    }
}
