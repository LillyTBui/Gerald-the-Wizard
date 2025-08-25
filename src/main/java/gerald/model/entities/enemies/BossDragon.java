package gerald.model.entities.enemies;
import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.utils.CreateBody;
import gerald.view.animation.AnimationResourceLoader;
import gerald.view.animation.Direction;

public class BossDragon extends Enemy{
    private Body bEnemy;
    private Direction direction = Direction.IDLE;

    int health;
    int damage = 30;

    // This variable is what hinders the enemy to be stuck in the wall when
    // colliding. when this is 0, it can change direction.
    int allowedToChangeDir = 0;

    boolean leftMove;
    boolean rightMove;
    boolean upMove;
    boolean downMove;
    boolean idle;

    Random random = new Random();

    public BossDragon(World world, int x, int y, int id, int health) {
        super(x, y, id, health);
        this.health = health;

        // create body of enemy
        createEnemyBox(world);
    }

    /**
     * Updates the movement of the boss and {@link Direction}.
     * 
     * @param dt - Delta time
     */
    public void update(float dt) {
        int horizontalForce = 0;
        int verticalForce = 0;

        if (leftMove) {
            horizontalForce -= 140 * dt;
            this.direction = Direction.LEFT;
            idle = false;
        }
        if (rightMove) {
            horizontalForce += 140 * dt;
            this.direction = Direction.RIGHT;
            idle = false;
        }
        if (upMove) {
            verticalForce += 140 * dt;
            this.direction = Direction.UP;
            idle = false;
        }
        if (downMove) {
            verticalForce -= 140 * dt;
            this.direction = Direction.DOWN;
            idle = false;
        } else if (!leftMove && !rightMove && !upMove && !downMove) {
            idle = true;
        }

        this.bEnemy.setLinearVelocity(horizontalForce, verticalForce);
    }

    /**
     * Visualize the boss' health value as a green and red bar. The green show how
     * much health the boss has left, while the red shows how much health it has lost
     * 
     * @param sb the spritebatch of the boss
     */
    @Override
    public void drawHP(SpriteBatch sb) {
        float bossBarScale = 0.05f; // used to scale the size of the bar
        barWidth = (int) ((int) this.getHealth() * bossBarScale);

        int xPos = (int) (this.bEnemy.getPosition().x * Constants.PPM - this.diff);
        int yPos = (int) (bEnemy.getPosition().y * Constants.PPM + 15);

        // draw the backside (red color) of the bar
        sb.draw(barBoxRed, xPos - 17, yPos, Constants.bossMaxHP * bossBarScale, this.barHeight);
        // draw the frontside (green color) of the bar
        sb.draw(barBox, xPos - 17, yPos, this.barWidth, this.barHeight);
    }


    public void changeDirection() {
        int state = random.nextInt(4);

        if (state == 0) {
            this.direction = Direction.RIGHT;
            setMoveRight();
        } else if (state == 1) {
            this.direction = Direction.LEFT;
            setMoveLeft();
        } else if (state == 2) {
            this.direction = Direction.UP;
            setMoveUp();
        } else if (state == 3) {
            this.direction = Direction.DOWN;
            setMoveDown();
        } 
    }

    public void setMoveRight() {
        this.rightMove = true;
        this.leftMove = false;
        this.upMove = false;
        this.downMove = false;
        this.idle = false;
    }

    public void setMoveLeft() {
        this.rightMove = false;
        this.leftMove = true;
        this.upMove = false;
        this.downMove = false;
        this.idle = false;
    }

    public void setMoveUp() {
        this.rightMove = false;
        this.leftMove = false;
        this.upMove = true;
        this.downMove = false;
        this.idle = false;
    }

    public void setMoveDown() {
        this.rightMove = false;
        this.leftMove = false;
        this.upMove = false;
        this.downMove = true;
        this.idle = false;
    }


    /**
     * Create body of enemy
     * 
     * @param world - our box2d world
     */
    private void createEnemyBox(World world) {
        this.bEnemy = CreateBody.createBox(world, (Enemy) this, (int) getXPosition(), (int) getYPosition(),
                45, 30, false, (short) Constants.BIT_ENEMY, (short) (Constants.BIT_WALL | Constants.BIT_SPELL | Constants.BIT_PLAYER));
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
    public int getXPosAnimation() {
        return (int) (this.bEnemy.getPosition().x * Constants.PPM - 11-25);
    }

    @Override
    public int getYPosAnimation() {
        return (int) (bEnemy.getPosition().y * Constants.PPM - 9-25);
    }

    @Override
    public int getWidthAnimation() {
        return 70;
    }

    @Override
    public int getHeightAnimation() {
        return 70;
    }

    @Override
    public Direction getAnimationMovement(){
        return this.direction;
    }  

    @Override
    public boolean isIdle() {
        return false;
    }

    @Override
    public Texture getSpriteSheet() {
        return AnimationResourceLoader.getDragonSheet();
    }
}

    
