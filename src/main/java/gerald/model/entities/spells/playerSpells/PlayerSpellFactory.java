package gerald.model.entities.spells.playerSpells;

import com.badlogic.gdx.physics.box2d.World;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;

public interface PlayerSpellFactory {
    Spell create(Player player, World world, int id);
}
