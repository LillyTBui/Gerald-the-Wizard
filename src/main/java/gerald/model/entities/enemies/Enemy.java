package gerald.model.entities.enemies;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;

import gerald.model.entities.LivingEntity;
import gerald.view.animation.IAnimation;

public abstract class Enemy extends LivingEntity implements IAnimation{

    public Enemy(float x, float y, int id, int health) {
        super(x, y, id, health);
    }

    public abstract Body getBody();

    public abstract int getDamage();

    public abstract void update(float dt);

    public abstract void changeDirection();
    
    public abstract void drawHP(SpriteBatch sb);
    
}
