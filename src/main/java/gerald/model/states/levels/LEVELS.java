package gerald.model.states.levels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Queue;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;

import gerald.controller.AIController;
import gerald.model.Constants;
import gerald.model.entities.Door;
import gerald.model.entities.enemies.Bat;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.enemies.Enemy;
import gerald.model.entities.enemies.EnemyFactory;
import gerald.model.entities.enemies.Rat;
import gerald.model.entities.enemies.Skeleton;
import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.pickup.Potion;
import gerald.model.entities.pickup.PotionFactory;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;
import gerald.model.entities.spells.enemySpells.EnemySpellFactory;
import gerald.model.entities.spells.playerSpells.FireSpell;
import gerald.model.entities.spells.playerSpells.LightningSpell;
import gerald.model.entities.spells.playerSpells.PlayerSpellFactory;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.State;
import gerald.model.states.Tilemaps.CellPosition;
import gerald.model.states.Tilemaps.GameMap;
import gerald.model.states.screens.GameOver;
import gerald.utils.PopUpMessage;
import gerald.utils.Sounds;
import gerald.view.GameView;

public abstract class LEVELS extends State {
    protected Player player;
    protected BitmapFont font = new BitmapFont();

    protected GameView gameView;
    protected AIController aiController;

    protected Door door;
    protected boolean isTouchingPotion = false;

    protected HashMap<Integer, Enemy> mapOfEnemies = new HashMap<>();
    protected HashMap<Integer, Spell> mapOfSpells = new HashMap<>();
    protected HashMap<Integer, Potion> mapOfPotions = new HashMap<>();

    protected GameMap map;
    protected World world;

    // id incrementer
    protected int nextId = 1;

    protected Queue<PopUpMessage> messageList = new LinkedList<>();

    Random random = new Random();

    private List<EnemyFactory> enemyFactories = new ArrayList<>();
    private List<EnemySpellFactory> enemySpellFactories = new ArrayList<>();
    private List<PlayerSpellFactory> spellFactories = new ArrayList<>();
    private List<PotionFactory> potionFactories = new ArrayList<>();

    private static final int POTION_TILE_ID = 66;
    private static final int ENEMY_TILE_ID = 8;

    Sounds music;
    boolean killedBoss = false;

    protected LEVELS(GameStateManager gsm) {
        super(gsm);

        enemyFactories.add((world1, x, y, id, health) -> new Bat(world1, x, y, id, health));
        enemyFactories.add((world1, x, y, id, health) -> new Skeleton(world1, x, y, id, health));
        enemyFactories.add((world1, x, y, id, health) -> new Rat(world1, x, y, id, health));

        spellFactories.add((player, world1, id) -> new LightningSpell(player, world1, id));
        spellFactories.add((player, world1, id) -> new FireSpell(player, world1, id));

        enemySpellFactories.add((enemy, world1, id) -> new DragonFireSpell(enemy, world1, id));

        potionFactories.add((world1, x, y, id) -> new HealthPotion(world1, x, y, id));
    }

    /**
     * Changes level to the given new level and disposes old resources and stops the
     * current music.
     * 
     * @param newLevel
     */
    public void changeLevel(State newLevel) {
        map.dispose(); // clear old map
        this.dispose();
        gsm.pop();
        if (music != null) {
            music.stopMusic();
        }
        gsm.push(newLevel);
    }

    /**
     * Adds a new message to be displayed.
     * 
     * @param msg - message to be displayed
     */
    public void addMessage(String msg) {
        this.messageList.add(new PopUpMessage(msg, font));
    }

    /**
     * Gets the queue of messages
     */
    public Queue<PopUpMessage> getMessageList() {
        return this.messageList;
    }

    /**
     * updates ID. This is important to keep order of the different spells and
     * enemies that are supposed to change ways or be eliminated from the
     * board/game.
     * 
     * @return id
     */
    public int updateId() {
        int id = nextId;
        nextId++;

        return id;
    }

    /**
     * Gets the map
     */
    public GameMap getMap() {
        return this.map;
    }

    /**
     * Gets the camera
     */
    public OrthographicCamera getCamera() {
        return cam;
    }

    /**
     * Gets the player
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Gets the door
     */
    public Door getDoor() {
        return this.door;
    }

    /**
     * Creates a player object in a given position and sets hasWand to true for this
     * object
     * 
     * @param world the world the game is in/uses
     * @param x     the x coordinate of the position
     * @param y     the y coordinate of the position
     * @return the player object
     */
    public Player spawnPlayerWithWand(World world, int x, int y) {
        Player player = new Player(world, x, y, 0, Constants.currentPlayerHP);
        player.setHasWand(true);
        return player;
    }

    /******** SPELLS ********/

    /** Gets the spell-values from the mapOfSpells */
    public Collection<Spell> getSpells() {
        return this.mapOfSpells.values();
    }

    /**
     * Gets a spesific spell based on the given id
     * 
     * @param id the id to decide the spell
     * @return the spell
     */
    public Spell getSpell(int id) {
        return this.mapOfSpells.get(id);
    }

    /**
     * Creates a spell-object and adds it to the mapOfSpells
     * 
     * @param spellType an int deciding the type of spell
     */
    public void createSpell(int spellType) {
        Spell spell = spellFactories.get(spellType).create(player, world, updateId());
        mapOfSpells.put(spell.getId(), spell);
    }

    /**
     * Creates a spell-object for enemies and adds it to the mapOfSpells
     * 
     * @param spellType an int deciding the type of spell
     */
    public void createEnemySpell(int spellType, Enemy enemy) {
        Spell spell = enemySpellFactories.get(spellType).create(enemy, world, updateId());
        mapOfSpells.put(spell.getId(), spell);
    }

    /**
     * Removes a spesific spell from the mapOfSpells based on the given id
     * 
     * @param id an int deciding which spell to remove
     */
    public void removeSpell(int id) {
        this.mapOfSpells.get(id).remove();
    }

    /**
     * Remove old spells and their body
     */
    public void removeOldSpells() {
        HashMap<Integer, Spell> keepSpells = new HashMap<>();

        if (!mapOfSpells.isEmpty()) {
            for (Spell spell : this.mapOfSpells.values()) {
                if (spell.getRemove()) {
                    this.world.destroyBody(spell.getBody());
                } else {
                    keepSpells.put(spell.getId(), spell);
                }
            }
        }
        mapOfSpells = keepSpells;
    }

    /**
     * Updates the camera so that it follows the player
     */
    public void updateCamera() {
        float xPositionPlayer = this.player.getBody().getPosition().x * Constants.PPM;
        float yPositionPlayer = this.player.getBody().getPosition().y * Constants.PPM;
        cam.position.set(xPositionPlayer, yPositionPlayer, 0);
        cam.update();
    }

    /******** DAMAGE ********/

    /**
     * Reduces the health value of an enemy. The damages is random between two
     * bounds
     * 
     * @param id   of the enemy
     * @param test a boolean representing wether it is used in a test
     */
    public void addDamageEnemy(int id, boolean test) {
        int damage = random.nextInt(10, 30);
        Enemy enemy = this.mapOfEnemies.get(id);
        enemy.reduceHealth(damage);
        if (enemy.getHealth() == 0) {
            removeEnemy(id);
            if (enemy instanceof BossDragon) {
                this.killedBoss = true;
                GameState.state = GameState.LVLFinal_VICTORY;
                music.stopPlayMusic(test);
            }
        }
    }

    /** Gets the value of the instance variable killedBoss */
    public boolean getKilledBoss() {
        return this.killedBoss;
    }

    /**
     * Reduces the health of the player.
     * 
     * @param player the player-object that takes damage
     * @param enemy  the enemy that deals the damage
     */
    public void addDamagePlayer(Player player, Enemy enemy) {
        int damage = enemy.getDamage();
        player.reduceHealth(damage);
        Constants.currentPlayerHP -= damage;
        if (player.getHealth() == 0) {
            music.stopMusic();
            gsm.push(new GameOver(gsm, world));
        }
    }

    /******** ENEMIES ********/

    /** Gets the enemy-values from the mapOfEnemies */
    public Collection<Enemy> getEnemyList() {
        return this.mapOfEnemies.values();
    }

    /** Gets the hashmap with enemies; mapOfEnemies */
    public HashMap<Integer, Enemy> getEnemyMap() {
        return this.mapOfEnemies;
    }

    /**
     * Remove enemy based on id and plays the sound of a monster dying
     * 
     * @param id of spell
     */
    public void removeEnemy(int id) {
        Sounds.monsterDieSound();
        this.mapOfEnemies.get(id).remove();
    }

    /**
     * Gets a list with tiles with ID = 8 (a specific floor tile). Used to place
     * enemies
     */
    public List<CellPosition> getEnemyTilesPosList() {
        TiledMapTileLayer tiledLayer = (TiledMapTileLayer) map.getMap().getLayers().get("bottom");

        int cols = tiledLayer.getWidth() * 16;
        int rows = tiledLayer.getHeight() * 16;
        List<CellPosition> floorTilesPos = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Cell cell = tiledLayer.getCell(row, col);
                if (cell != null && cell.getTile().getId() == ENEMY_TILE_ID) {
                    int x = row * 16;
                    int y = col * 16;
                    CellPosition pos = new CellPosition(x, y);
                    floorTilesPos.add(pos);
                }
            }
        }
        return floorTilesPos;
    }

    /**
     * Spawns enemies with random "type" in every position in a given list
     * 
     * @param enemyPosList list with enemy positions
     */
    public void spawnEnemies(Iterable<CellPosition> enemyPosList) {
        int id = 0;

        for (CellPosition pos : enemyPosList) {
            int enemyType = random.nextInt(enemyFactories.size());
            Enemy enemy = enemyFactories.get(enemyType).create(world, pos.row(), pos.col(), id, Constants.enemyMaxHP);
            mapOfEnemies.put(id, enemy);
            id++;
        }
    }

    /**
     * Gets a list with tiles with a specific floor tile; POTION_TILE_ID
     * Used to place potions
     */
    public List<CellPosition> getPotionTilesPosList() {
        TiledMapTileLayer tiledLayer = (TiledMapTileLayer) map.getMap().getLayers().get("bottom");

        int cols = tiledLayer.getWidth() * 16;
        int rows = tiledLayer.getHeight() * 16;
        List<CellPosition> floorTilesPos = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Cell cell = tiledLayer.getCell(row, col);
                if (cell != null && cell.getTile().getId() == POTION_TILE_ID) {
                    int x = row * 16 + 10;
                    int y = col * 16 + 10;
                    CellPosition pos = new CellPosition(x, y);
                    floorTilesPos.add(pos);
                }
            }
        }
        return floorTilesPos;
    }

    /**
     * Spawns potions in every position in a given list
     * 
     * @param potionPosList list with potion-positions
     */
    public void spawnPotions(List<CellPosition> potionPosList) {
        int id = 0;

        for (CellPosition pos : potionPosList) {
            int potionType = random.nextInt(potionFactories.size());
            Potion potion = potionFactories.get(potionType).create(world, pos.row(), pos.col(), id);
            mapOfPotions.put(id, potion);
            id++;
        }
    }

    /**
     * Gets the userData of the given fixture if ot is an instance of the
     * Class Enemy
     */
    public Enemy getEnemy(Fixture fix) {
        if (fix.getUserData() instanceof Enemy) {
            return (Enemy) fix.getUserData();
        }
        return null;
    }

    /**
     * Remove old enemy and their body
     */
    public void removeOldEnemy() {
        HashMap<Integer, Enemy> keepEnemy = new HashMap<>();

        if (!mapOfEnemies.isEmpty()) {
            for (Enemy enemy : this.mapOfEnemies.values()) {
                if (enemy.getRemove()) {
                    this.world.destroyBody(enemy.getBody());
                } else {
                    keepEnemy.put(enemy.getId(), enemy);
                }
            }
        }
        mapOfEnemies = keepEnemy;
    }

    /******** POTIONS ********/

    /**
     * Gets the potion-values in the HashMap with potions
     */
    public Collection<Potion> getPotionList() {
        return this.mapOfPotions.values();
    }

    /**
     * Gets the HashMap with potions
     */
    public HashMap<Integer, Potion> getPotionMap() {
        return this.mapOfPotions;
    }

    /**
     * Removes a spesific potion based on a given id
     * 
     * @param id int to decide which potion to remove
     */
    public void removePotion(int id) {
        this.mapOfPotions.get(id).remove();
    }

    /**
     * Gets the boolean value for wether theplayer is touching a potion or not
     */
    public boolean getIsTouchingPotion() {
        return this.isTouchingPotion;
    }

    /**
     * Assign the variable to either true or false depending on whether the player
     * wants to pick up the {@link HealthPotion}.
     * 
     * @param t true/false
     */
    public void setPickUpPotion(boolean t) {
        this.isTouchingPotion = t;
    }

    /**
     * Sets the HP of {@link Player} to its max.
     */
    public void healing() {
        this.player.setFullHealth(Constants.playerMaxHP);
        Constants.currentPlayerHP = Constants.playerMaxHP;
        this.isTouchingPotion = false;
    }

    /**
     * Removes old potions 
     */
    public void removeOldPotion() {
        HashMap<Integer, Potion> keepPotion = new HashMap<>();

        if (!mapOfPotions.isEmpty()) {
            for (Potion potion : this.mapOfPotions.values()) {
                if (potion.getRemove()) {
                    this.world.destroyBody(potion.getBody());
                    potion.dispose();
                } else {
                    keepPotion.put(potion.getId(), potion);
                }
            }
        }
        mapOfPotions = keepPotion;
    }

    @Override
    public void update(float dt) {
    }

    @Override
    public void render(SpriteBatch sb) {
    }

    @Override
    public void dispose() {
    }
}
