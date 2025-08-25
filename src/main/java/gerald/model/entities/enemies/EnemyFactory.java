package gerald.model.entities.enemies;

import com.badlogic.gdx.physics.box2d.World;

public interface EnemyFactory {
    Enemy create(World world, int x, int y, int id, int health);
}
