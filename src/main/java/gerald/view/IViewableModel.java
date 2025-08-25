package gerald.view;

import java.util.Collection;
import java.util.HashMap;

import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.pickup.Chest;
import gerald.model.entities.pickup.Wand;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.model.states.Tilemaps.GameMap;


/**
 * Methods needed to view the game.
 * Includes getting all the game objects to draw on the game
 */
public interface IViewableModel {
    
    /** @return the map of the model
     * 
     * OBS! this is just a temporary solution. We need a class Map, where subclasses can inherit
     */
    public GameMap getMap();

    /** @return the {@link Player} of the model. */
    public Player getPlayer();

    /** @return the {@link Enemy} of the model. */
    public Collection<Enemy> getEnemyList();

    /** @return the {@link Spell} of the model based on the ID */
    public Collection<Spell> getSpells();
}