package gerald.model.entities.pickup;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.utils.CreateBody;

public class Wand extends Entity {

    private Texture sprite;

    private Body bWand;

    private boolean shouldRemove;

    private int counter;

    public Wand(World world, int x, int y, int id) {
        super(x, y, id);

        this.shouldRemove = false;
        this.counter = 0;

        sprite = new Texture(Gdx.files.internal("utils/Wand.png"));

        createWand(world);
    }

    public Wand(World world, int x, int y, int id, boolean spriteBool) {
        super(x, y, id);

        this.shouldRemove = false;
        this.counter = 0;

        if (!spriteBool) {
            sprite = null;
        }

        createWand(world);
    }

    public void draw(SpriteBatch sb) {
        sb.draw(sprite, this.bWand.getPosition().x * Constants.PPM - 8, this.bWand.getPosition().y * Constants.PPM - 8);
    }

    public void update() {
        int horizontalForce = 0;
        int verticalForce = 0;

        counter++;

        if (counter < 50) {
            verticalForce += 100 * Gdx.graphics.getDeltaTime();
        } 

        this.bWand.setLinearVelocity(horizontalForce, verticalForce);
    }

    public void dispose() {
        sprite.dispose();
    }

    public Body getBody() {
        return this.bWand;
    }

    /**
     * Set remove to True
     */
    public void remove() {
        this.shouldRemove = true;
    }

    /**
     * Decides if the wand should be removed or not
     * 
     * @return - True or False
     */
    public boolean getRemove() {
        return this.shouldRemove;
    }

    /**
     * Create body for wand
     * 
     * @param world - our box2d world
     */
    private void createWand(World world) {
        this.bWand = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                10, 10, false, (short) Constants.BIT_WAND_OR_BOOK, (short) (Constants.BIT_PLAYER));
    }

}
