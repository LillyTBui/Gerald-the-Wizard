package gerald.model.states.screens;

import java.util.Set;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;

import gerald.controller.Controller;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.levels.Tutorial;
import gerald.utils.LongMessage;
import gerald.utils.Messages;
import gerald.utils.Sounds;

public class GameLore extends Screen{
    
    private FitViewport viewport;

    private static final int FRAME_COLS2 = 3, FRAME_COLS3 = 10, FRAME_ROWS = 1; 

    // Load the sprite sheet as a Texture
    Texture bookOnPillowTexture; 
    Texture bookStolen; 
    Texture batFlyAwayTexture;
    TextureRegion currentFrame;
    TextureRegion bookOnPillow;

    Sprite sprite;
    TextureRegion[][] tmp1;
    TextureRegion[][] tmp2;
    TextureRegion[][] tmp3;
    
    //ANIMATION OF CREDITS
    Animation<TextureRegion> bookStoleAnimation;
    Animation<TextureRegion> batFlyAwayAnimation;

    // A variable for tracking elapsed time for the animation
    float stateTime;

    //TEXT
    private BitmapFont font = new BitmapFont();
    private LongMessage lore;
    private int gameWidth = Gdx.graphics.getWidth();
    private int gameHeight = Gdx.graphics.getHeight();
    private Rectangle textBox;

    //our booleans to track the animations supposed to show
    boolean showBookOnPillow = true;
    boolean showBookGone = false;
    boolean showBatFlyAway = false;
    boolean startGame = false;

    int counter = 0;

    public GameLore(GameStateManager gsm, World world) {
        super(gsm);
        super.world = world;

        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        initializeViewport(new FitViewport(width, height), width, height);

        resetCamera(viewport.getWorldWidth(), viewport.getWorldHeight());

        loadResources();

        Set<String> winSet = Messages.getLoreSet();
        lore = new LongMessage(winSet);

        Gdx.input.setInputProcessor(new Controller(this));

        GameState.state = GameState.LORE;
        Sounds.playMusic(GameState.state);
    }

    private void loadResources() {
        // Load the sprite sheet as a Texture
        bookOnPillowTexture = new Texture(Gdx.files.internal("screens/opening/book.png"));
        bookOnPillow = new TextureRegion(bookOnPillowTexture, 0, 0, bookOnPillowTexture.getWidth(), bookOnPillowTexture.getHeight());
        bookStolen = new Texture(Gdx.files.internal("screens/opening/book-gone.png"));
        batFlyAwayTexture = new Texture(Gdx.files.internal("screens/opening/book-stolen.png"));
        
        // split the sprite sheet into rows of images
        // tmp1 = TextureRegion.split(bookOnPillow, bookOnPillow.getWidth() / FRAME_COLS1, bookOnPillow.getHeight() / FRAME_ROWS);
        tmp2 = TextureRegion.split(bookStolen, bookStolen.getWidth() / FRAME_COLS2, bookStolen.getHeight() / FRAME_ROWS);
        tmp3 = TextureRegion.split(batFlyAwayTexture, batFlyAwayTexture.getWidth() / FRAME_COLS3, batFlyAwayTexture.getHeight() / FRAME_ROWS);

        bookStoleAnimation = new Animation<>(0.4f, tmp2[0]); // Duration adjusted for 12 seconds total
        batFlyAwayAnimation = new Animation<>(2.2f, tmp3[0]); // Adjusted for 28 seconds total
    }

    @Override
    public void update(float dt) {
        lore.update();        
    }


    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);
        sb.begin();

        stateTime += Gdx.graphics.getDeltaTime(); // Update state time with the elapsed time since last frame

        // Managing the sequence of animations by checking the time
        if (stateTime <= 40.0f) { // Duration for texture region of book
            showBookOnPillow = true;
            showBookGone = false;
            showBatFlyAway = false;
            
        } else if (stateTime <= 48.5f) { // Next seconds (book is gone)
            showBookOnPillow = false;
            showBookGone = true;
            showBatFlyAway = false;
            if (stateTime <= 40.5f) {
                Sounds.stopMusic();
                GameState.state = GameState.BOOK_GONE_LORE; 
                Sounds.playMusic(GameState.state);
            }
        } else if (stateTime <= 70.5f) { // Next seconds for the bat flying away with the book
            showBookOnPillow = false;
            showBookGone = false;
            showBatFlyAway = true;
        }

        if (stateTime >= 70.5f){
            startGame = true;
        }
        if (startGame){
            startGame();
        }

        if (showBookOnPillow) {
            currentFrame = bookOnPillow;
        } else if (showBookGone) {
            currentFrame = bookStoleAnimation.getKeyFrame(stateTime - 40.0f, true);
        } else if (showBatFlyAway) {
            currentFrame = batFlyAwayAnimation.getKeyFrame(stateTime - 48.5f, true);
        } 
        

        if (currentFrame != null) {
            sb.draw(currentFrame, 0, 0, gameWidth, gameHeight); // Adjust position as needed
        }
    
        sb.end();

        lore.draw();

    }

    @Override
    public void dispose() {
        bookOnPillowTexture.dispose();
        bookStolen.dispose();
        batFlyAwayTexture.dispose();
        font.dispose();
    }

    /**
     * skips the lore ang goes straight to the {@link Tutorial} state. Obs. we did not use this, but could if we decide to further develop the game.
     */
    public void startGame() {
        dispose();
        Sounds.stopMusic();
        gsm.push(new Tutorial(gsm, world));
    }


    /**
     * Draws the textbox of the button for debugging.
     */
    protected void drawTextBox() {
        ShapeRenderer shapeRenderer = new ShapeRenderer();
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.rect(textBox.x, textBox.y, textBox.width, textBox.height);
        shapeRenderer.end();
    }

    @Override
    public void resize(int width, int height) {
        synchronized (this) {
            viewport.update(width, height, true);
            viewport.apply();

            // Update camera's viewport dimensions
            cam.viewportWidth = viewport.getWorldWidth();
            cam.viewportHeight = viewport.getWorldHeight();

            // Set camera position
            cam.position.set(cam.viewportWidth / 2, cam.viewportHeight / 2, 0);
            cam.update();
        }
    }

    /**
     * Initialize viewport with the current screen width and height, and apply
     * changes.
     * 
     * @param width  - of screen
     * @param height - of screen
     */
    private void initializeViewport(FitViewport fitViewport, int width, int height) {
        viewport = fitViewport;
        viewport.update(width, height, true);
        viewport.apply();
    }
}
