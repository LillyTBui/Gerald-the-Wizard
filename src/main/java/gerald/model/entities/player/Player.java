package gerald.model.entities.player;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.model.entities.LivingEntity;
import gerald.utils.CreateBody;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;
import gerald.view.animation.IAnimation;

/**
 * Player sprite for the game.
 * Is a living entity. Can move left, right, up and down, and shoot spells if it
 * has a wand.
 */
public class Player extends LivingEntity implements IAnimation {
    private Direction direction = Direction.IDLE;
    private Body bPlayer;

    // Movement variables
    private boolean leftMove;
    private boolean rightMove;
    private boolean upMove;
    private boolean downMove;
    private boolean idle;

    private boolean hasWand = false;

    public Player(World world, int x, int y, int id, int health) {
        super(x, y, id, health);

        // create box2d body for player
        createPlayerBox(world);
    }

    /**
     * Updates the movement of the player and {@link Direction}.
     * 
     * @param dt - Delta time
     */
    public void update(float dt) {
        // initial force. When the force is 0, the player is not moving.
        int horizontalForce = 0;
        int verticalForce = 0;
        int force = 100; // determines how fast the player moves

        if (leftMove) {
            horizontalForce -= force;
            this.direction = Direction.LEFT;
        } else if (rightMove) {
            horizontalForce += force;
            this.direction = Direction.RIGHT;
        } else if (upMove) {
            verticalForce += force;
            this.direction = Direction.UP;
        } else if (downMove) {
            verticalForce -= force;
            this.direction = Direction.DOWN;
        }

        if (!leftMove && !rightMove && !upMove && !downMove) {
            idle = true;
        } else {
            idle = false;
        }

        // move the player based on the force
        this.bPlayer.setLinearVelocity(horizontalForce * dt, verticalForce * dt);
    }

    /**
     * Draws the HP bar of the {@link Player} based on its health.
     * The HP bar will automatically be reduced when the player gets damage.
     * 
     * @param sb
     */
    public void drawHP(SpriteBatch sb) {
        this.barWidth = (int) ((int) this.getHealth() * this.barScale);

        // calculate x and y position for the HP bar
        int xPos = (int) (this.bPlayer.getPosition().x * Constants.PPM - this.diff);
        int yPos = (int) (this.bPlayer.getPosition().y * Constants.PPM + 15);

        // draw the backside (red color) of the bar
        sb.draw(barBoxRed, xPos, yPos, Constants.playerMaxHP * this.barScale, this.barHeight);
        // draw the frontside (green color) of the bar
        sb.draw(barBox, xPos, yPos, this.barWidth, this.barHeight);
    }

    /**
     * Get the body of {@link Player}.
     * 
     * @return body
     */
    public Body getBody() {
        return this.bPlayer;
    }

    /**
     * Get hasWand variable from {@link Player}. This variable decides if the player
     * can shoot spells.
     * 
     * @return True or False
     */
    public boolean getHasWand() {
        return this.hasWand;
    }

    /**
     * Change value of hasWand variable of {@link Player}.
     * 
     * @param t - True or False
     */
    public void setHasWand(boolean t) {
        this.hasWand = t;
    }

    /**
     * Set leftMove to True or False. It will decide the movement of the player.
     * 
     * @param t - True or False
     */
    public void setMoveLeft(boolean t) {
        leftMove = t;
    }

    /**
     * Set rightMove to True or False. It will decide the movement of the player.
     * 
     * @param t - True or False
     */
    public void setMoveRight(boolean t) {
        rightMove = t;
    }

    /**
     * Set upMove to True or False. It will decide the movement of the player.
     * 
     * @param t - True or False
     */
    public void setMoveUp(boolean t) {
        upMove = t;
    }

    /**
     * Set downMove to True or False. It will decide the movement of the player.
     * 
     * @param t - True or False
     */
    public void setMoveDown(boolean t) {
        downMove = t;
    }

    /**
     * Check if the player is Idle or not.
     * 
     * @return True if the player is idle, False otherwise
     */
    public boolean isIdle() {
        return idle;
    }

    /**
     * Create player body used for collision and interactions with other box2d
     * objects. Need to specify the x position, y position, width, height and if it
     * is static or dynamic.
     * 
     * @param world - box2d world
     */
    private void createPlayerBox(World world) {
        this.bPlayer = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                10, 17, false, (short) Constants.BIT_PLAYER,
                (short) (Constants.BIT_WALL | Constants.BIT_WAND_OR_BOOK | Constants.BIT_OBJECT | Constants.BIT_ENEMY
                        | Constants.BIT_POTION | Constants.BIT_SPELL | Constants.BIT_DOOR));
    }

    /**
     * Change the old spritesheet of the player with the given spritesheet.
     * 
     * @param texture - new spritesheet
     */
    public void changeSpriteSheet() {
        this.hasWand = true;
    }

    @Override
    public int getXPosAnimation() {
        return (int) (this.bPlayer.getPosition().x * Constants.PPM - 13);
    }

    @Override
    public int getYPosAnimation() {
        return (int) (bPlayer.getPosition().y * Constants.PPM - 10);
    }

    @Override
    public int getWidthAnimation() {
        return 26;
    }

    @Override
    public int getHeightAnimation() {
        return 26;
    }

    @Override
    public Direction getAnimationMovement() {
        return this.direction;
    }

    @Override
    public Texture getSpriteSheet() {
        if (this.hasWand){
            return AnimationResourceLoader.getPlayerWandSheet();
        } else {
            return AnimationResourceLoader.getPlayerSheet();
        }
    }
}