package gerald.model.states.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.controller.AIController;
import gerald.controller.CollisionContactListener;
import gerald.controller.Controller;
import gerald.controller.IControllableModel;

import gerald.model.Constants;
import gerald.model.entities.Door;

import gerald.model.entities.player.Player;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.GameMap;
import gerald.view.GameView;
import gerald.view.IViewableModel;

public class LVL1 extends LEVELS implements IViewableModel, IControllableModel {

    private AIController aiController;
    private GameView gameView;
    private World world;

    private GameMap map;
    private Player player;
    private Door door;

    FitViewport viewport;

    public LVL1(GameStateManager gsm, World world) {
        super(gsm);

        viewport = new FitViewport(Constants.GAME_WIDTH, Constants.GAME_HEIGHT);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        viewport.apply();

        cam.setToOrtho(false, Constants.GAME_WIDTH / 3, Constants.GAME_HEIGHT / 3);
        cam.update();

        // create box2d world
        this.world = world;

        // create background
        GameState.state = GameState.LVL1;
        this.map = new GameMap(world);

        // create entities
        this.player = spawnPlayerWithWand(world, 240, 400);

        this.door = (new Door(this.world, 380, 440, updateId()));
        // set view
        this.gameView = new GameView(this);

        // set contact listener
        this.world.setContactListener(new CollisionContactListener(this));

        // set player controller
        Gdx.input.setInputProcessor(new Controller(this));
        this.aiController = new AIController(this);

        super.gameView = this.gameView;
        super.aiController = this.aiController;

        super.aiController = this.aiController;
        super.player = this.player;
        super.door = this.door;

        super.mapOfEnemies = this.mapOfEnemies;
        super.mapOfSpells = this.mapOfSpells;

        super.map = this.map;
        super.world = this.world;

        music.playMusic(GameState.state);

        spawnEnemies(getEnemyTilesPosList());
        spawnPotions(getPotionTilesPosList());
    }

    /** Test constructor */
    public LVL1(GameStateManager gsm, World world, GameMap gameMap) {
        super(gsm);

        GameState.state = GameState.LVL1;
        this.world = world;

        this.map = gameMap;
        super.map = this.map;

        this.player = new Player(this.world, 48, 280, 0, 100);
        super.player = this.player;

        this.door = (new Door(this.world, 380, 440, updateId()));
        super.door = this.door;
    }

    @Override
    public void update(float dt) {
        world.step(1 / 60f, 6, 2);

        super.player.update(dt);
        super.aiController.update();

        // if the door is opened change level
        if (door.isOpen()) {
            changeLevel(new LVL2(gsm, new World(new Vector2(0, 0), false)));
        }

        // if (door.isOpen()) {
        // map.dispose(); // clear old map
        // this.dispose();
        // gsm.pop();
        // // music.stopMusic();
        // // gsm.push(new LVL2(gsm, new World(new Vector2(0, 0), false)));
        // }

        // remove spells if hitting the wall or enemies
        removeOldSpells();

        // remove enemy if it's health drops to 0
        removeOldEnemy();

        // remove potion if picked up
        removeOldPotion();

    }

    @Override
    public void render(SpriteBatch sb) {
        updateCamera();
        sb.setProjectionMatrix(cam.combined);

        super.gameView.render(cam, sb);
    }

    @Override
    public void resize(int width, int height) {
        synchronized (this) {
            viewport.update(width, height, true);
            viewport.apply();
        }
    }

    @Override
    public void dispose() {
        world.dispose();
    }

}
