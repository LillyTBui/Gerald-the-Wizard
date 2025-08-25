package gerald.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import gerald.model.Constants;
import gerald.model.entities.spells.Spell;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;
import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.pickup.Book;
import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.pickup.Wand;
import gerald.model.entities.player.Player;
import gerald.model.states.State;
import gerald.model.states.levels.LEVELS;
import gerald.model.states.levels.LVLFinal;
import gerald.model.states.levels.Tutorial;
import gerald.utils.Messages;
import gerald.utils.Sounds;


public class CollisionContactListener implements ContactListener {

    private State currentState;

    public CollisionContactListener(State state) {
        this.currentState = state;
    }

    /**
     * check for collision between filtered box2d bodies
     * <p>
     * <h4>SOURCE CODE:</h4>
     * <ul>
     * <li>Author: icarumbas</li>
     * <li>Date: 18.04.2019</li>
     * <li>Title: Use a contact listener between bodies who has filter in LibGDX
     * box2D</li>
     * <li>URL:
     * https://stackoverflow.com/questions/55747109/use-a-contact-listener-between-bodies-who-has-filter-in-libgdx-box2d/</li>
     * </ul>
     */
    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {
        short firstBit = contact.getFixtureA().getFilterData().categoryBits;
        short secondBit = contact.getFixtureB().getFilterData().categoryBits;

        if (this.currentState instanceof Tutorial) {
            // Open chest if the player touches it
            if ((firstBit | secondBit) == (Constants.BIT_OBJECT | Constants.BIT_PLAYER)) {
                contact.setEnabled(false);
                ((Tutorial) this.currentState).setOpenChest(true);
                ((Tutorial) this.currentState).getChest().openChest();

                // make sure to only display the message once
                if (Messages.getMessageSet().contains("PICK_UP_MSG")) {
                    ((Tutorial) this.currentState).addMessage(Messages.PICK_UP_MSG);
                    Messages.removeMessageLine("PICK_UP_MSG");
                }
            }

            // display message about enemies and potions 
            if ((firstBit | secondBit) == (Constants.BIT_ENEMY | Constants.BIT_SPELL)) {
                if (Messages.getMessageSet().contains("ENEMY_MSG")) {
                    ((Tutorial) this.currentState).addMessage(Messages.ENEMY_MSG);
                    Messages.removeMessageLine("ENEMY_MSG");
                }
                if (Messages.getMessageSet().contains("POTION_MSG")) {
                    ((Tutorial) this.currentState).addMessage(Messages.POTION_MSG);
                    Messages.removeMessageLine("POTION_MSG");
                }
            }

            // Remove the wand if the player picks it up
            if ((firstBit | secondBit) == (Constants.BIT_WAND_OR_BOOK | Constants.BIT_PLAYER)) {
                contact.setEnabled(false);
                if (((Tutorial) this.currentState).getIsTouchingWand()) {
                    removeWand(contact.getFixtureA(), contact.getFixtureB());
                    ((Tutorial) this.currentState).changePlayerSpriteSheet();
                    ((Tutorial) this.currentState).addMessage(Messages.WAND_MSG);
                    Messages.removeMessageLine("WAND_MSG");
                    Sounds.pickUpSound();
                }
            }
        }

        if (this.currentState instanceof LEVELS) {
            // Remove the potion if the player picks it up
            if ((firstBit | secondBit) == (Constants.BIT_POTION | Constants.BIT_PLAYER)) {
                contact.setEnabled(false);
                if (((LEVELS) this.currentState).getIsTouchingPotion()) {
                    removePotion(contact.getFixtureA(), contact.getFixtureB());
                    ((LEVELS) this.currentState).healing();
                    Sounds.pickUpSound();
                }
            }

            // Change direction of enemy if they hit a wall
            if ((firstBit | secondBit) == (Constants.BIT_WALL | Constants.BIT_ENEMY)) {
                // find out if its Fixture A or B that is the spell
                if (contact.getFixtureA().getUserData() instanceof Enemy) {
                    ((LEVELS) this.currentState).getEnemy(contact.getFixtureA()).changeDirection();
                } else if (contact.getFixtureB().getUserData() instanceof Enemy) {
                    ((LEVELS) this.currentState).getEnemy(contact.getFixtureB()).changeDirection();
                }
            }

            // Remove spell if it hits the wall
            if ((firstBit | secondBit) == (Constants.BIT_WALL | Constants.BIT_SPELL)) {
                removeSpell(contact.getFixtureA(), contact.getFixtureB());
            }

            // Remove spell if it hits enemy and remove enemy if it's health is zero
            if ((firstBit | secondBit) == (Constants.BIT_ENEMY | Constants.BIT_SPELL)) {
                removeSpell(contact.getFixtureA(), contact.getFixtureB());
                removeEnemy(contact.getFixtureA(), contact.getFixtureB());
            }

            // play hurt sounds if player touch enemies
            if ((firstBit | secondBit) == (Constants.BIT_PLAYER | Constants.BIT_ENEMY)) {
                Sounds.hurtSound();
                contact.setEnabled(false);
            }

            // door opening if player touches it
            if ((firstBit | secondBit) == (Constants.BIT_DOOR | Constants.BIT_PLAYER)) {
                contact.setEnabled(false);
                ((LEVELS) this.currentState).getDoor().openDoor();
            }
        }

        if (this.currentState instanceof LVLFinal) {
            // Remove spell if it hits the player
            if ((firstBit | secondBit) == (Constants.BIT_PLAYER | Constants.BIT_SPELL)) {
                removeSpell(contact.getFixtureA(), contact.getFixtureB());
                Sounds.hurtSound();
            }
            // Remove the book if the player picks it up
            if ((firstBit | secondBit) == (Constants.BIT_WAND_OR_BOOK | Constants.BIT_PLAYER)) {
                contact.setEnabled(false);
                if (((LVLFinal) this.currentState).getIsTouchingBook()) {
                    removeBook(contact.getFixtureA(), contact.getFixtureB());
                    Sounds.pickUpSound();
                }
            }
        }       
    }


    /**
     * Remove wand if the player picks it up.
     * 
     * @param a Fixture
     * @param b Fixture
     */
    private void removeWand(Fixture a, Fixture b) {
        int wandId = -1;

        if (a.getUserData() instanceof Wand) {
            wandId = ((Wand) a.getUserData()).getId();
        } else if (b.getUserData() instanceof Wand) {
            wandId = ((Wand) b.getUserData()).getId();
        }

        if (wandId != -1) {
            // tell the model which wand to remove by ID
            ((Tutorial) this.currentState).removeWand(wandId);
        }
    }

    /**
     * Remove spell if it hits the wall or enemy
     * 
     * @param a Fixture
     * @param b Fixture
     */
    private void removeSpell(Fixture a, Fixture b) {
        int spellId = -1;

        // find out if its Fixture A or B that is the spell
        if (a.getUserData() instanceof Spell) {
            spellId = ((Spell) a.getUserData()).getId();
        } else if (b.getUserData() instanceof Spell) {
            spellId = ((Spell) b.getUserData()).getId();
        }

        if (spellId != -1) {
            // tell the model which spell to remove by ID
            ((LEVELS) this.currentState).removeSpell(spellId);
        }
    }


    /**
     * Damage enemy when the player attacks it. When it's health is reduced to zero,
     * it removes the enemy
     * 
     * @param a Fixture
     * @param b Fixture
     */
    private void removeEnemy(Fixture a, Fixture b) {
        int enemyID = -1;

        if (a.getUserData() instanceof Enemy) {
            enemyID = ((Enemy) a.getUserData()).getId();
        } else if (b.getUserData() instanceof Enemy) {
            enemyID = ((Enemy) b.getUserData()).getId();
        }

        if (enemyID != -1) {
            ((LEVELS) this.currentState).addDamageEnemy(enemyID, false); // denne metoden kaller på removeEnemy() fra Model
        }
    }

    private void removePotion(Fixture a, Fixture b) {
        int potionID = -1;

        if (a.getUserData() instanceof HealthPotion) {
            potionID = ((HealthPotion) a.getUserData()).getId();
        } else if (b.getUserData() instanceof HealthPotion) {
            potionID = ((HealthPotion) b.getUserData()).getId();
        }

        if (potionID != -1) {
            // tell the model which potion to remove by ID
            ((LEVELS) this.currentState).removePotion(potionID);
        }
    }

    private void removeBook(Fixture a, Fixture b) {
        int bookID = -1;

        if (a.getUserData() instanceof Book) {
            bookID = ((Book) a.getUserData()).getId();
        } else if (b.getUserData() instanceof Book) {
            bookID = ((Book) b.getUserData()).getId();
        }

        if (bookID != -1) {
            ((LVLFinal) this.currentState).removeBook(bookID);
        }
    }


    private void damagePlayer(Fixture a, Fixture b) {
        Fixture enemyFix;
        Fixture playerFix;

        if (a.getUserData() instanceof Enemy && b.getUserData() instanceof Player) {
            enemyFix = a;
            playerFix = b;
            ((LEVELS) this.currentState).addDamagePlayer((Player) playerFix.getUserData(),
                    (Enemy) enemyFix.getUserData());
        } else if (b.getUserData() instanceof Enemy && a.getUserData() instanceof Player) {
            enemyFix = b;
            playerFix = a;
            ((LEVELS) this.currentState).addDamagePlayer((Player) playerFix.getUserData(),
                    (Enemy) enemyFix.getUserData());
        }
    }


    private void damagePlayer2(Fixture a, Fixture b) {
        Fixture enemyFix;
        Fixture playerFix;

        if (a.getUserData() instanceof DragonFireSpell && b.getUserData() instanceof Player) {
            enemyFix = a;
            playerFix = b;
            ((LVLFinal) this.currentState).addDamagePlayer2((Player) playerFix.getUserData(), (DragonFireSpell) enemyFix.getUserData());
        }
        else if (b.getUserData() instanceof DragonFireSpell && a.getUserData() instanceof Player) {
            enemyFix = b;
            playerFix = a;
            ((LVLFinal) this.currentState).addDamagePlayer2((Player) playerFix.getUserData(), (DragonFireSpell) enemyFix.getUserData());
        }        
    }

    @Override
    public void beginContact(Contact contact) {
        short firstBit = contact.getFixtureA().getFilterData().categoryBits;
        short secondBit = contact.getFixtureB().getFilterData().categoryBits;

        if (this.currentState instanceof LEVELS){
            // Take damage if enemy hits player
            if ((firstBit | secondBit) == (Constants.BIT_PLAYER | Constants.BIT_ENEMY)) {
                damagePlayer(contact.getFixtureA(), contact.getFixtureB());
            }
        }

        if (this.currentState instanceof LVLFinal) {
            // Take damage if dragonfire hits player
            if ((firstBit | secondBit) == (Constants.BIT_PLAYER | Constants.BIT_SPELL)) {
                damagePlayer2(contact.getFixtureA(), contact.getFixtureB());
            }
        }

        
    }

    @Override
    public void endContact(Contact contact) {
    }

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {
    }

    
}
