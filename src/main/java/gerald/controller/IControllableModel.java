package gerald.controller;

import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.model.entities.spells.playerSpells.LightningSpell;

/**
 * Methods needed to control the entities in the game.
 * Includes moving player, shooting, and removing entities
 */
public interface IControllableModel {    
    /** @return the {@link Player} of the model*/
    public Player getPlayer();

    /**
     * creates a new {@link Spell} and adds this to the list of spells (mapOfSpells) 
     * */
    public void createSpell(int spellType/*, boolean test*/);
    
    /**
     * removes the id of the {@link LightningSpell}
     * @param id of spell */
    public void removeSpell(int id);

    /**
     * Assign the variable to either true or false depending on whether the player
     * wants to pick up the {@link HealthPotion}.
     * 
     * @param t true/false
     */
    public void setPickUpPotion(boolean t);
}
