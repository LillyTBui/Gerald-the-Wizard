package gerald.model.entities.enemies;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.utils.CreateBody;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

public class Rat extends Enemy {
    private Direction direction = Direction.RIGHT;
    private Body bEnemy;

    int health;
    int damage = 30;

    boolean moveRight = true;

    // This variable is what hinders the enemy to be stuck in the wall when
    // colliding. when this is 0, it can change direction.
    int allowedToChangeDir = 0;

    public Rat(World world, int x, int y, int id, int health) {
        super(x, y, id, health);
        this.health = health;
        // create body of enemy
        createEnemyBox(world);
    }

    /**
     * Updates the movement of the rat and {@link Direction}.
     * 
     * @param dt - Delta time
     */
    public void update(float dt) {
        // if 0 the enemy wont move
        int horizontalForce = 0;
        int verticalForce = 0;

        if (moveRight) {
            horizontalForce += 140 * dt;
            direction = Direction.RIGHT;
        } else {
            horizontalForce -= 140 * dt;
            direction = Direction.LEFT;
        }

        if (allowedToChangeDir > 0) {
            allowedToChangeDir -= 1;
        }

        this.bEnemy.setLinearVelocity(horizontalForce, verticalForce);
    }

    /**
     * Visualize the rat's health value as a green and red bar. The green show how
     * much health the rat has left, while the red shows how much health it has lost
     * 
     * @param sb the spritebatch of the rat
     */
    @Override
    public void drawHP(SpriteBatch sb) {
        barWidth = (int) ((int) this.getHealth() * barScale);

        int xPos = (int) (this.bEnemy.getPosition().x * Constants.PPM - this.diff);
        int yPos = (int) (bEnemy.getPosition().y * Constants.PPM + 15);

        // draw the backside (red color) of the bar
        sb.draw(barBoxRed, xPos, yPos, Constants.enemyMaxHP * barScale, this.barHeight);
        // draw the frontside (green color) of the bar
        sb.draw(barBox, xPos, yPos, this.barWidth, this.barHeight);
    }

    /**
     * Get direction of enemy which decides the direction of movement.
     * 
     * @return True if the enemy moves to the right
     */
    public boolean getDirection() {
        return moveRight;
    }

    /**
     * Change the direction of enemy to the opposite direction.
     */
    public void changeDirection() {
        if (allowedToChangeDir == 0) {
            moveRight = !moveRight;
            allowedToChangeDir = 2;
        }
    }

    /**
     * Create body of enemy
     * 
     * @param world - our box2d world
     */
    private void createEnemyBox(World world) {
        this.bEnemy = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                10, 8, false, (short) Constants.BIT_ENEMY, (short) (Constants.BIT_WALL | Constants.BIT_SPELL | Constants.BIT_PLAYER));
    }

    /**
     * Gets the body of the enemy
     */
    public Body getBody() {
        return this.bEnemy;
    }

    /**
     * Gets the damage of the enemy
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
        return (int) (this.bEnemy.getPosition().x * Constants.PPM - 11+5);
    }

    @Override
    public int getYPosAnimation() {
        return (int) (bEnemy.getPosition().y * Constants.PPM - 9+6);
    }

    @Override
    public int getWidthAnimation() {
        return 12;
    }

    @Override
    public int getHeightAnimation() {
        return 12;
    }

    @Override
    public boolean isIdle() {
        return false;
    }

    @Override
    public Texture getSpriteSheet() {
        return AnimationResourceLoader.getRatSheet();
    }
}
