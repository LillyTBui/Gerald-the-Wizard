package gerald.model.entities.pickup;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.Entity;

public abstract class Potion extends Entity {

    public Potion(float x, float y, int id) {
        super(x, y, id);
    }

    public abstract void draw(SpriteBatch sb);
    public abstract void dispose();
    public abstract Body getBody();
    public abstract void remove();
    public abstract boolean getRemove();
    protected abstract void createPotion(World world);
    
}
