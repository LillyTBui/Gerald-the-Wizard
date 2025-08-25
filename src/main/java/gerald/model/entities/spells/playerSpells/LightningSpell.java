package gerald.model.entities.spells.playerSpells;

import gerald.model.Constants;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.utils.CreateBody;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

public class LightningSpell extends Spell {
    private Body bSpell;
    private boolean shouldRemove = false;

    private Direction direction = Direction.IDLE;
    private int animationWidth;
    private int animationHeight;
    private int animationXPos;
    private int animationYPos;

    public LightningSpell(Player player, World world, int id) {
        super(player.getBody().getPosition().x * Constants.PPM,
                player.getBody().getPosition().y * Constants.PPM, id);

        float spellX = player.getBody().getPosition().x * Constants.PPM;
        float spellY = player.getBody().getPosition().y * Constants.PPM;

        // create body of the spell for collision
        this.bSpell = CreateBody.createBox(world, this, (int) spellX, (int) spellY, 5, 5, false,
                (short) Constants.BIT_SPELL, (short) (Constants.BIT_ENEMY | Constants.BIT_WALL));
        this.direction = player.getAnimationMovement();
        initializeAnimationValues(direction);

    }

    /**
     * Continuously shoot the spell based on player direction.
     */
    public void update() {
        int horizontalForce = 0;
        int verticalForce = 0;

        if (this.direction.equals(Direction.LEFT)) {
            horizontalForce -= 150 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.RIGHT)) {
            horizontalForce += 150 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.UP)) {
            verticalForce += 150 * Gdx.graphics.getDeltaTime();
        }
        if (this.direction.equals(Direction.DOWN) || this.direction.equals(Direction.IDLE)) {
            verticalForce -= 150 * Gdx.graphics.getDeltaTime();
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
        this.animationWidth = 30;
        this.animationHeight = 20;

        if (this.direction.equals(Direction.LEFT)) {
            this.animationXPos = (int) (this.bSpell.getPosition().x * Constants.PPM - 2);
            this.animationYPos = (int) (bSpell.getPosition().y * Constants.PPM) - 10;
        } else if (this.direction.equals(Direction.RIGHT)) {
            this.animationWidth = 30;
            this.animationHeight = 20;
            this.animationXPos = (int) (this.bSpell.getPosition().x * Constants.PPM - 27);
            this.animationYPos = (int) (bSpell.getPosition().y * Constants.PPM) - 10;
        } else if (this.direction.equals(Direction.UP)) {
            this.animationWidth = 20;
            this.animationHeight = 40;
            this.animationXPos = (int) (this.bSpell.getPosition().x * Constants.PPM - 10);
            this.animationYPos = (int) (bSpell.getPosition().y * Constants.PPM) - 30;
        } else if (this.direction.equals(Direction.DOWN) || this.direction.equals(Direction.IDLE)) {
            this.animationWidth = 20;
            this.animationHeight = 40;
            this.animationXPos = (int) (this.bSpell.getPosition().x * Constants.PPM - 10);
            this.animationYPos = (int) (bSpell.getPosition().y * Constants.PPM) - 12;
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
        return AnimationResourceLoader.getLightningSpellSheet();
    }

    /** A function for testing */
    public int getAnimationHeight(){
        return this.animationHeight;
    }

    /**A function made for testing */
    public int getAnimationWidth(){
        return this.animationWidth;
    }
}
