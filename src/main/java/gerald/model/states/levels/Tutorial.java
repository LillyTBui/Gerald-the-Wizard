package gerald.model.states.levels;

import java.util.Collection;
import java.util.HashMap;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.controller.AIController;
import gerald.controller.CollisionContactListener;
import gerald.controller.Controller;
import gerald.controller.IControllableModel;

import gerald.model.Constants;
import gerald.model.entities.Door;
import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.pickup.Chest;
import gerald.model.entities.pickup.Wand;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.utils.LongMessage;
import gerald.utils.Messages;
import gerald.utils.PopUpMessage;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.GameMap;

import gerald.view.GameView;
import gerald.view.IViewableModel;

/**
 * Tutorial level of the game.
 */
public class Tutorial extends LEVELS implements IViewableModel, IControllableModel {
    private Player player;
    private GameMap map;
    private World world;

    private GameView gameView;
    private AIController aiController;

    private Chest chest;
    private Door door;
    private boolean openChest = false;

    //private HashMap<Integer, Enemy> listOfEnemies = new HashMap<>();
    //private HashMap<Integer, Spell> listOfSpells = new HashMap<>();
    private HashMap<Integer, Wand> mapOfWands = new HashMap<>();

    private boolean isTouchingWand = false;

    FitViewport viewport;

    public Tutorial(GameStateManager gsm, World world) {
        super(gsm);

        viewport = new FitViewport(Constants.GAME_WIDTH, Constants.GAME_HEIGHT);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        viewport.apply();

        cam.setToOrtho(false, Constants.GAME_WIDTH / 3, Constants.GAME_HEIGHT / 3);
        cam.update();

        // create box2d world
        this.world = world;

        // create background
        GameState.state = GameState.TUT;
        this.map = new GameMap(world);

        // create entities //70, 70,
        this.player = new Player(this.world, 48, 280, 0, Constants.playerMaxHP);

        this.chest = (new Chest(this.world,100, 100, updateId()));

        this.door = (new Door(this.world, 160, 10, updateId()));

        // set view
        this.gameView = new GameView(this);

        // set contact listener
        this.world.setContactListener(new CollisionContactListener(this));

        // set player controller
        Gdx.input.setInputProcessor(new Controller(this));
        this.aiController = new AIController(this);

        super.map = this.map;
        super.world = this.world;

        super.gameView = this.gameView;
        super.aiController = this.aiController;

        super.player = this.player;
        super.mapOfEnemies = this.mapOfEnemies;
        super.mapOfSpells = this.mapOfSpells;
        super.door = this.door;

        // add message to be displayed in the beginning
        if (Messages.getMessageSet().contains("MOVE_MSG")) {
            messageList.add(new PopUpMessage(Messages.MOVE_MSG, font));
        }
        

        spawnEnemies(getEnemyTilesPosList()); 
        spawnPotions(getPotionTilesPosList());
        music.playMusic(GameState.state);
    }

    // Constructor for testing
    public Tutorial(GameStateManager gsm, World world, Boolean test) {
        super(gsm);
        this.world = world;
        super.world = this.world;

        this.player = new Player(this.world, 48, 280, 0, Constants.playerMaxHP);
        super.player = this.player;
    }

    @Override
    public void update(float dt) {
        world.step(1 / 60f, 6, 2);

        super.player.update(dt);
        super.aiController.update();

        // if the chest is open the wand should appear
        if (openChest) {
            createWand();
        }

        if (!mapOfWands.isEmpty()) {
            for (Wand wand : mapOfWands.values()) {
                wand.update();
            }
        }

        // if the door is opened change level
        if (door.isOpen()) {
            map.dispose(); // clear old map
            this.dispose();
            gsm.pop();
            music.stopMusic();
            gsm.push(new LVL1(gsm, new World(new Vector2(0, 0), false)));
        }

        // remove wand if picked up
        removeOldWand();

        // remove spells if hitting the wall or enemies
        removeOldSpells();

        // remove enemy if it's health drops to 0
        removeOldEnemy();

        // remove potion if picked up
        removeOldPotion();
    }

    @Override
    public void resize(int width, int height) {
        synchronized (this) {
            viewport.update(width, height, true);
            viewport.apply();
        }
    }

    @Override
    public void render(SpriteBatch sb) {
        updateCamera();
        sb.setProjectionMatrix(cam.combined);

        super.gameView.render(cam, sb);
    }

    @Override
    public void dispose() {
        world.dispose();
    }

    public Chest getChest() {
        return this.chest;
    }

    public boolean getOpenChest() {
        return this.openChest;
    }

    /**
     * Set true or false depending on if the chest is open or not.
     * 
     * @param t - true / false
     */
    public void setOpenChest(boolean t) {
        this.openChest = t;
    }

    public boolean getIsTouchingWand() {
        return this.isTouchingWand;
    }

    public Collection<Wand> getWands() {
        return this.mapOfWands.values();
    }

    /**
     * Create a new {@link Wand}.
     */
    public void createWand() {
        if (this.mapOfWands.isEmpty() && !this.player.getHasWand()) {
            Wand wand = new Wand(this.world, 100, 100, updateId()); 
            this.mapOfWands.put(wand.getId(), wand);
        }
    }

    /**
     * Removes a spesific wand from the HashMap with wands
     * 
     * @param id int to decide which want to remove
     */
    public void removeWand(int id) {
        this.mapOfWands.get(id).remove();
    }

    /**
     * Assign the variable to either true or false depending on whether the player
     * wants to pick up the wand.
     * 
     * @param t true/false
     */
    public void setPickUpWand(boolean t) {
        this.isTouchingWand = t;
    }

    /**
     * Remove old wand and their body
     */
    public void removeOldWand() {
        HashMap<Integer, Wand> keepWand = new HashMap<>();

        if (!mapOfWands.isEmpty()) {
            for (Wand wand : this.mapOfWands.values()) {
                if (wand.getRemove()) {
                    this.world.destroyBody(wand.getBody());
                    wand.dispose();
                } else {
                    keepWand.put(wand.getId(), wand);
                }
            }
        }
        mapOfWands = keepWand;
    }

    /**
     * Change the {@link Player} spritesheet when the player picks up a wand.
     */
    public void changePlayerSpriteSheet() {
        this.player.changeSpriteSheet();
    }


}
