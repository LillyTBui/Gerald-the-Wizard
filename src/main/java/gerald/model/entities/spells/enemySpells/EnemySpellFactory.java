package gerald.model.entities.spells.enemySpells;

import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.spells.Spell;

public interface EnemySpellFactory {
    Spell create(Enemy enemy, World world, int id);
}
