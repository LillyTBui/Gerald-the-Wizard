package gerald.controller;

import com.badlogic.gdx.Gdx;

import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.spells.Spell;
import gerald.model.states.State;
import gerald.model.states.levels.LEVELS;

public class AIController {
    private State currentState;

    public AIController(State state) {
        this.currentState = state;
    }

    public void update() {
        if (this.currentState instanceof LEVELS) {
            if (!((LEVELS) this.currentState).getEnemyList().isEmpty()) {
                for (Enemy enemy : ((LEVELS) this.currentState).getEnemyList()) {
                    enemy.update(Gdx.graphics.getDeltaTime());
                }
            }

            if (!((LEVELS) this.currentState).getSpells().isEmpty()) {
                for (Spell spell : ((LEVELS) this.currentState).getSpells()) {
                    spell.update();
                }
            }
        }
    }
}
