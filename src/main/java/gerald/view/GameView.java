package gerald.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.pickup.Book;
import gerald.model.entities.pickup.Potion;
import gerald.model.entities.pickup.Wand;
import gerald.model.entities.spells.Spell;
import gerald.model.states.State;
import gerald.model.states.levels.LEVELS;
import gerald.model.states.levels.LVLFinal;
import gerald.model.states.levels.Tutorial;
import gerald.model.states.screens.GameLore;
import gerald.model.states.screens.GameWin;
import gerald.utils.LongMessage;
import gerald.utils.PopUpMessage;
import gerald.view.animation.AnimationDrawer;
import gerald.view.animation.IAnimationSpell;

/**
 * Responsible for drawing everything related to the {@link LEVELS}.
 */
public class GameView {
    private State currentState;
    private PopUpMessage popUpMsg = null;
    private SpriteBatch msgSpriteBatch;

    public GameView(State state) {
        this.currentState = state;
        this.popUpMsg = ((LEVELS) this.currentState).getMessageList().poll();
        this.msgSpriteBatch = new SpriteBatch();
    }

    /**
     * Draws things on the screen. Need to use SpriteBatch as a container for
     * anything that we need to draw. Everything we draw must be placed between
     * SpriteBatch.begin() and SpriteBatch.end().
     * 
     * @param spriteBatch
     */
    public void render(OrthographicCamera cam, SpriteBatch spriteBatch) {
        float deltaTime = Gdx.graphics.getDeltaTime();

        spriteBatch.begin();

        if (this.currentState instanceof LEVELS) {
            ((LEVELS) this.currentState).getMap().render(cam, spriteBatch);
            // draw player
            AnimationDrawer.drawAnimation(spriteBatch, ((LEVELS) this.currentState).getPlayer(), deltaTime);
            ((LEVELS) this.currentState).getPlayer().drawHP(spriteBatch);

            // draw all enemies
            if (!((LEVELS) this.currentState).getEnemyList().isEmpty()) {
                for (Enemy enemy : ((LEVELS) this.currentState).getEnemyList()) {
                    AnimationDrawer.drawAnimation(spriteBatch, enemy, deltaTime);
                    enemy.drawHP(spriteBatch);
                }
            }

            // draw potions
            if (!((LEVELS) this.currentState).getPotionList().isEmpty()) {
                for (Potion potion : ((LEVELS) this.currentState).getPotionList()) {
                    potion.draw(spriteBatch);
                }
            }

            // draw all the spells
            if (!((LEVELS) this.currentState).getSpells().isEmpty()) {
                for (Spell spell : ((LEVELS) this.currentState).getSpells()) {
                    if (spell instanceof IAnimationSpell) {
                        AnimationDrawer.drawAnimation(spriteBatch, (IAnimationSpell) spell, deltaTime);
                    } else {
                        AnimationDrawer.drawAnimation(spriteBatch, spell, deltaTime);
                    }
                }
            }
        }

        if (this.currentState instanceof Tutorial) {
            ((Tutorial) this.currentState).getChest().draw(spriteBatch);

            // draw wand
            if (!((Tutorial) this.currentState).getWands().isEmpty()) {
                for (Wand wand : ((Tutorial) this.currentState).getWands()) {
                    wand.draw(spriteBatch);
                }
            }
        }

        if (this.currentState instanceof LVLFinal) {
            if (!((LVLFinal) this.currentState).getBookList().isEmpty()) {
                for (Book book : ((LVLFinal) this.currentState).getBookList()) {
                    book.draw(spriteBatch);
                }
            }
        }

        spriteBatch.end();

        // make sure the pop up message is drawn above anything else
        // messages need to be drawn using its own spritebatch
        if (this.currentState instanceof LEVELS) {
            if (this.popUpMsg != null) {
                if (!this.popUpMsg.getRemoveMessage()) {
                    popUpMsg.update(deltaTime);
                    popUpMsg.draw(this.msgSpriteBatch);
                } else {
                    getNextMessage();
                }
            } else if (this.popUpMsg == null) {
                getNextMessage();
            }
        }
    }

    /**
     * Gets the next message of the message list if it is not empty or reset
     * popUpMsg to be null.
     */
    private void getNextMessage() {
        if (!((LEVELS) this.currentState).getMessageList().isEmpty()) {
            this.popUpMsg = ((LEVELS) this.currentState).getMessageList().poll();
        }
    }
}
