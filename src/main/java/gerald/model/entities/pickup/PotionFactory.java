package gerald.model.entities.pickup;

import com.badlogic.gdx.physics.box2d.World;

public interface PotionFactory {
    Potion create(World world, int x, int y, int id);
}
