package gerald.model.entities.pickup;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.utils.CreateBody;

public class HealthPotion extends Potion {

    private Texture sprite;
    private Boolean shouldRemove = false;
    private Body bPotion;

    public HealthPotion(World world, float x, float y, int id) {
        super(x, y, id);
        
        sprite = new Texture(Gdx.files.internal("entities/potions/potion_green.png"));

        createPotion(world);
    }

    public void draw(SpriteBatch sb) {
        sb.draw(sprite, this.bPotion.getPosition().x * Constants.PPM - 8, 
                this.bPotion.getPosition().y * Constants.PPM - 8, 15, 15);
    }

    public void dispose() {
        sprite.dispose();
    }

    public Body getBody() {
        return this.bPotion;
    }

    /**
     * Set remove to True
     */
    public void remove() {
        this.shouldRemove = true;
    }

    /**
     * Decides if the healthpotion should be removed or not
     * 
     * @return - True or False
     */
    public boolean getRemove() {
        return this.shouldRemove;
    }

    /**
     * Create body for healthpotion
     * 
     * @param world - our box2d world
     */
    protected void createPotion(World world) {
        this.bPotion = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                10, 10, true, (short) Constants.BIT_POTION, (short) (Constants.BIT_PLAYER));
    }

    
}
