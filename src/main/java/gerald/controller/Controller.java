package gerald.controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector2;

import gerald.model.Constants;
import gerald.model.states.State;
import gerald.model.states.levels.LEVELS;
import gerald.model.states.levels.LVLFinal;
import gerald.model.states.levels.Tutorial;
import gerald.model.states.screens.GameOver;
import gerald.model.states.screens.GameWin;
import gerald.model.states.screens.Menu;
import gerald.model.states.screens.MenuSettings;
import gerald.utils.Sounds;

public class Controller implements InputProcessor {
    private State currentState;

    public Controller(State state) {
        this.currentState = state;
    }

    @Override
    public boolean keyDown(int keycode) {
        // exit game in any state
        if (keycode == Input.Keys.ESCAPE) {
            System.exit(0);
        }

        if (this.currentState instanceof LEVELS) {
            // walking sounds
            if (Sounds.getWalkingTimer() == null) {
                Sounds.initiateWalkingTimer();
            } else {
                Sounds.clearWalkingTimer(); // Clear any existing tasks
            }

            // case RIGHT_HAND
            if (Constants.keyboardSettings == KeyboardState.RIGHT) {
                if (keycode == Input.Keys.LEFT) {
                    ((LEVELS) this.currentState).getPlayer().setMoveLeft(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.RIGHT) {
                    ((LEVELS) this.currentState).getPlayer().setMoveRight(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.UP) {
                    ((LEVELS) this.currentState).getPlayer().setMoveUp(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.DOWN) {
                    ((LEVELS) this.currentState).getPlayer().setMoveDown(true);
                    Sounds.startWalking();
                }
            }

            // case LEFT_HAND:
            if (Constants.keyboardSettings == KeyboardState.LEFT) {
                if (keycode == Input.Keys.W) {
                    ((LEVELS) this.currentState).getPlayer().setMoveUp(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.A) {
                    ((LEVELS) this.currentState).getPlayer().setMoveLeft(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.S) {
                    ((LEVELS) this.currentState).getPlayer().setMoveDown(true);
                    Sounds.startWalking();
                } else if (keycode == Input.Keys.D) {
                    ((LEVELS) this.currentState).getPlayer().setMoveRight(true);
                    Sounds.startWalking();
                }
            }

            if (keycode == Input.Keys.SPACE) {
                // player can only shoot spells if he has a wand
                if (((LEVELS) this.currentState).getPlayer().getHasWand()) {
                    // shoot spell
                    ((LEVELS) this.currentState).createSpell(Constants.LIGHTNING_SPELL);
                    Sounds.playSpellSound(Constants.LIGHTNING_SPELL);
                }
            } 
            
            if (keycode == Input.Keys.C) {
                ((LEVELS) this.currentState).setPickUpPotion(true);
            }

            if (!((LEVELS) this.currentState).getPlayer().isIdle()) {
                Sounds.startWalking();
            }
        }

        if (this.currentState instanceof Tutorial) {
            if (keycode == Input.Keys.C) {
                ((Tutorial) this.currentState).setPickUpWand(true); // pick up wand
            }
        }

        if (this.currentState instanceof LVLFinal) {
            if (keycode == Input.Keys.C) {
                ((LVLFinal) this.currentState).setPickUpBook(true); // pick up book
            }
        }

        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        if (this.currentState instanceof LEVELS) {
            if (Sounds.getWalkingTimer() != null) {
                Sounds.stopWalkingTimer(); // Stop the timer when the movement key is released
                Sounds.clearWalkingTimer(); // Clear any remaining tasks
                Sounds.setWalkingTimer(); // Set the timer reference to null
            }

            if (keycode == Input.Keys.LEFT) {
                ((LEVELS) this.currentState).getPlayer().setMoveLeft(false);
            } else if (keycode == Input.Keys.RIGHT) {
                ((LEVELS) this.currentState).getPlayer().setMoveRight(false);
            } else if (keycode == Input.Keys.UP) {
                ((LEVELS) this.currentState).getPlayer().setMoveUp(false);
            } else if (keycode == Input.Keys.DOWN) {
                ((LEVELS) this.currentState).getPlayer().setMoveDown(false);
            } else if (keycode == Input.Keys.W) {
                ((LEVELS) this.currentState).getPlayer().setMoveUp(false);
            } else if (keycode == Input.Keys.A) {
                ((LEVELS) this.currentState).getPlayer().setMoveLeft(false);
            } else if (keycode == Input.Keys.S) {
                ((LEVELS) this.currentState).getPlayer().setMoveDown(false);
            } else if (keycode == Input.Keys.D) {
                ((LEVELS) this.currentState).getPlayer().setMoveRight(false);
            } else if (keycode == Input.Keys.C) {
                ((LEVELS) this.currentState).setPickUpPotion(false);
            }
        }

        if (this.currentState instanceof Tutorial) {
            if (keycode == Input.Keys.C) {
                ((Tutorial) this.currentState).setPickUpWand(false); // pick up wand
            }
        }

        if (this.currentState instanceof LVLFinal) {
            if (keycode == Input.Keys.C) {
                ((LVLFinal) this.currentState).setPickUpBook(false);
            }
        }

        return true;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        Vector2 target = new Vector2(screenX, screenY);
        if (currentState instanceof Menu) {
            ((Menu) currentState).getViewport().unproject(target);

            if (((Menu) currentState).pointInButton(target.x, target.y, "settings")) {
                ((Menu) currentState).goToSettings();
            } else if (((Menu) currentState).pointInButton(target.x, target.y, "start")) {
                ((Menu) currentState).startGame();
            } else if (((Menu) currentState).pointInButton(target.x, target.y, "exit")) {
                System.exit(0);
            }
        }

        if (currentState instanceof MenuSettings) {
            ((MenuSettings) currentState).getViewport().unproject(target);

            // check if player clicks the left settings button
            if (((MenuSettings) currentState).pointInButton(target.x, target.y, "left")) {
                ((MenuSettings) currentState).setLeftSettings();
            }
            // check if player clicks the right settings button
            else if (((MenuSettings) currentState).pointInButton(target.x, target.y, "right")) {
                ((MenuSettings) currentState).setRightSettings();
            }
            // check if player clicks the menu button
            else if (((MenuSettings) currentState).pointInButton(target.x, target.y, "menu")) {
                ((MenuSettings) currentState).backToMenu();
            }
        }

        if (currentState instanceof GameOver) {
            ((GameOver) currentState).getViewport().unproject(target);
            // check if player wants to retry the game(go back to the menu)
            if (((GameOver) currentState).pointInButton(target.x, target.y)) {
                ((GameOver) currentState).backToMenu();

            }
        }

        if (currentState instanceof GameWin) {
            ((GameWin) currentState).getViewport().unproject(target);

            // check if player wants to retry the game(go back to the menu)
            if (((GameWin) currentState).pointInButton(target.x, target.y)) {
                ((GameWin) currentState).backToMenu();
            }
        }

        return true;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        Vector2 target = new Vector2(screenX, screenY);
        // create hover effect over buttons
        if (currentState instanceof Menu) {
            ((Menu) currentState).getViewport().unproject(target);

            if (((Menu) currentState).pointInButton(target.x, target.y, "settings")) {
                ((Menu) currentState).setHover("settings");
            } else if (((Menu) currentState).pointInButton(target.x, target.y, "start")) {
                ((Menu) currentState).setHover("start");
            } else if (((Menu) currentState).pointInButton(target.x, target.y, "exit")) {
                ((Menu) currentState).setHover("exit");
            } else {
                ((Menu) currentState).setHover("default");
            }
        }

        if (currentState instanceof MenuSettings) {
            ((MenuSettings) currentState).getViewport().unproject(target);

            if (((MenuSettings) currentState).pointInButton(target.x, target.y, "left")) {
                ((MenuSettings) currentState).setHover("left");
            } else if (((MenuSettings) currentState).pointInButton(target.x, target.y, "right")) {
                ((MenuSettings) currentState).setHover("right");
            } else if (((MenuSettings) currentState).pointInButton(target.x, target.y, "menu")) {
                ((MenuSettings) currentState).setHover("menu");
            } else {
                ((MenuSettings) currentState).setHover("default");
            }
        }

        if (currentState instanceof GameOver) {
            ((GameOver) currentState).getViewport().unproject(target);

            if (((GameOver) currentState).pointInButton(target.x, target.y)) {
                ((GameOver) currentState).setHover(true);
            } else {
                ((GameOver) currentState).setHover(false);
            }
        }

        if (currentState instanceof GameWin) {
            ((GameWin) currentState).getViewport().unproject(target);

            if (((GameWin) currentState).pointInButton(target.x, target.y)) {
                ((GameWin) currentState).setHover(true);
            } else {
                ((GameWin) currentState).setHover(false);
            }
        }

        return true;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }

}
