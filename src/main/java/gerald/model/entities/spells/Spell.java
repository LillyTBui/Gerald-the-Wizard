package gerald.model.entities.spells;

import com.badlogic.gdx.physics.box2d.Body;

import gerald.model.entities.Entity;
import gerald.view.animation.IAnimation;

public abstract class Spell extends Entity implements IAnimation{

    public Spell(float x, float y, int id) {
        super(x, y, id);
    }

    public abstract void update();
    public abstract Body getBody();
}
