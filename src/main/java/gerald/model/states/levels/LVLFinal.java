package gerald.model.states.levels;

import java.util.Collection;
import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.controller.AIController;
import gerald.controller.CollisionContactListener;
import gerald.controller.Controller;
import gerald.controller.IControllableModel;
import gerald.model.Constants;
import gerald.model.entities.enemies.BossDragon;
import gerald.model.entities.pickup.Book;
import gerald.model.entities.player.Player;
import gerald.model.entities.spells.Spell;
import gerald.model.entities.spells.enemySpells.DragonFireSpell;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.Tilemaps.GameMap;
import gerald.model.states.screens.GameOver;
import gerald.model.states.screens.GameWin;
import gerald.utils.Sounds;
import gerald.view.GameView;
import gerald.view.IViewableModel;

public class LVLFinal extends LEVELS implements IViewableModel, IControllableModel {
    
    private AIController aiController;
    private GameView gameView;
    private World world;
    
    private GameMap map;
    private Player player;

    private static final int bossID = 0;
    private BossDragon boss;

    private float timeSpell = 0;
    private float timeDir = 1;
    private static final float TIME_OUT_SPELL = 2;
    private static final float TIME_OUT_DIRECTION = 2;

    private boolean isTouchingBook = false;
    private HashMap<Integer, Book> mapOfBooks = new HashMap<>();

    private int pickedUp = 0;
    //private Door door;

    FitViewport viewport;

    public LVLFinal(GameStateManager gsm, World world) {
        super(gsm);

        viewport = new FitViewport(Constants.GAME_WIDTH, Constants.GAME_HEIGHT);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        viewport.apply();

        cam.setToOrtho(false, Constants.GAME_WIDTH / 3, Constants.GAME_HEIGHT / 3);
        cam.update();

        // create box2d world
        this.world = world;
        
        // create background
        GameState.state = GameState.LVLFinal_BOSS;
        this.map = new GameMap(world);

        // create entities
        this.player = spawnPlayerWithWand(world, 240, 40);

        this.boss = new BossDragon(world, 240, 242, bossID, Constants.bossMaxHP);
        mapOfEnemies.put(bossID, boss);
        
        //this.door = (new Door(this.world, 110, 455, updateId())); //TODO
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
        //super.door = this.door;

        super.mapOfEnemies = this.mapOfEnemies;
        super.mapOfSpells = this.mapOfSpells;

        super.map = this.map;
        super.world = this.world;

        music.playMusic(GameState.state);
    }

    // Constructor for tests
    public LVLFinal(GameStateManager gsm, World world, boolean test) {
        super(gsm);
        this.world = world;
        super.world = this.world;
    }

    @Override
    public void update(float dt) {
        world.step(1 / 60f, 6, 2);

        super.player.update(dt);
        super.aiController.update();

        // if the door is opened change level
        /*if (door.isOpen()) { todo "book"
            map.dispose(); // clear old map
            this.dispose();
            gsm.pop();
            music.stopMusic();
            //gsm.push(new LVL4(gsm, world));
        }*/

        if (!killedBoss) {
            timeSpell += Gdx.graphics.getDeltaTime();
            if (timeSpell > TIME_OUT_SPELL) {
                createEnemySpell(0, boss);;
                Sounds.playFireSpellSound();
                timeSpell -= TIME_OUT_SPELL;
            }

            timeDir += Gdx.graphics.getDeltaTime();
            if (timeDir > TIME_OUT_DIRECTION) {
                this.boss.changeDirection();
                timeDir -= TIME_OUT_DIRECTION;
            }
        }
        
        if (killedBoss && pickedUp < 1) {
            createBook();
            pickedUp++;
            // if (pickedUp >= 1){
            //     dispose();
            //     music.stopMusic();
            //     gsm.push(new GameWin(gsm, world));
            // }
        }

        // remove spells if hitting the wall or enemies
        removeOldSpells();

        // remove enemy if it's health drops to 0
        removeOldEnemy();

        // remove book if picked up
        removeOldBook();

        //go over to credits if game is won
        gameWon();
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

    /**
     * Reduces the health of the player if hit by a DragonFireSpell
     * @param player the pleyer which is hit
     * @param spell the DragonFireSpell
     */
    public void addDamagePlayer2(Player player, DragonFireSpell spell) {
        int damage = spell.getDamage();
        player.reduceHealth(damage);
        if (player.getHealth() == 0) {
            music.stopMusic();
            gsm.push(new GameOver(gsm, world));
        }
    }

    /**
     * Sets the instance variable isTouchingBook to the given boolean value
     * @param t
     */
    public void setPickUpBook(boolean t) {
        this.isTouchingBook = t;
    }    

    /**
     * Gets the boolean value for wether the player is touching the Book or not
     */
    public boolean getIsTouchingBook() {
        return this.isTouchingBook;
    }


    /**
     * Get the book-values from the HashMap with Books
     */
    public Collection<Book> getBookList() {
        return this.mapOfBooks.values();
    }


    /**
     * Get the HashMap with Books
     */
    public HashMap<Integer, Book> getBookMap() {
        return this.mapOfBooks;
    }


    /**
     * Gets one spesific book based on the given int
     * @param id int to decide which book to get
     * @return the spesific book
     */
    public Book getBook(int id) {
        return this.mapOfBooks.get(id);
    }

    /**
     * Sets the instance variable shouldRemove of a spesific book to true
     * (which is done by using the remove-method on the book)
     * @param id int to decide which book to get
     */
    public void removeBook(int id) {
        this.mapOfBooks.get(id).remove();
    }

    /**
     * Creates a Book-object and adds it to the HashMap with books.
     * It uses a different constructor for the Book based on whether it is used
     * for test purposes or not
     * @param test
     */
    public void createBook() {
            Book book = new Book(world, 440, 330);
            this.mapOfBooks.put(0, book);
        
    }

    /**
     * Remove old wand and their body
     */
    public void removeOldBook() {
        HashMap<Integer, Book> keepBook = new HashMap<>();

        if (!mapOfBooks.isEmpty()) {
            for (Book book : this.mapOfBooks.values()) {
                if (book.getRemove()) {
                    this.world.destroyBody(book.getBody());
                    book.dispose();
                } else {
                    keepBook.put(book.getId(), book);
                }
            }
        }
        mapOfBooks = keepBook;
    }


    /**
     * Go over to credits if the came is won
     */
    public void gameWon(){
        if ((mapOfBooks.isEmpty()) && killedBoss) {
            map.dispose();
            this.dispose();
            gsm.pop();
            music.stopMusic();
            gsm.push(new GameWin(gsm, world));
        }
    }
}
