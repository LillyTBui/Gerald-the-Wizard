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
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import gerald.controller.Controller;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.utils.LongMessage;
import gerald.utils.Messages;
import gerald.utils.PopUpMessage;
import gerald.utils.Sounds;

public class GameWin extends Screen {
    private static final int FRAME_COLS1 = 2, FRAME_COLS2 = 4, FRAME_COLS3 = 3, FRAME_ROWS = 1;
    private LongMessage creditsLines;

    private FitViewport viewport;
    private GlyphLayout glyphLayout;
    private BitmapFont font;

    // Load the sprite sheet as a Texture
    public Texture background2_tea1;
    public Texture background3_tea2;
    public Texture background1_balcony;
    public Texture background_bookretrieved;
    TextureRegion currentFrame;

    Sprite sprite;
    TextureRegion[][] tmp1;
    TextureRegion[][] tmp2;
    TextureRegion[][] tmp3;
    TextureRegion[][] tmp4;

    // private Texture background;

    // ANIMATION OF CREDITS
    public Animation<TextureRegion> teamakeAnimation1;
    public Animation<TextureRegion> teamakeAnimation2;
    public Animation<TextureRegion> teadrinkAnimation;
    public Animation<TextureRegion> bookAnimation;

    // A variable for tracking elapsed time for the animation
    float stateTime;

    // Button
    private Texture singleButton;
    private TextureRegion singularButton;
    private TextureRegion singularPushButton;
    public boolean isHovering = false;

    private int gameWidth = Gdx.graphics.getWidth();
    private int gameHeight = Gdx.graphics.getHeight();

    private Rectangle textBox;

    public int menubtnX;
    public int menubtnY;
    private float scale = 2f;

    public boolean bookretrieved = true;
    public boolean teamaking1 = false;
    public boolean teamaking2 = false;
    public boolean teadrinking = false;
    public boolean showButton = false;

    boolean showText = false;

    private float margin = 50;
    private float marginHeight = 200;
    private float buttonWidth = 200;
    private float buttonHeight = 100;

    public GameWin(GameStateManager gsm, World world) {
        super(gsm);
        super.world = world;

        loadResources();

        Set<String> winSet = Messages.getCreditsSet();
        creditsLines = new LongMessage(winSet);
        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();

        initializeViewport(new FitViewport(width, height), width, height);

        resetCamera(viewport.getWorldWidth(), viewport.getWorldHeight());

        initializeTextures(new Texture(Gdx.files.internal("screens/menu/buttons-singular.png")));

        menubtnX = (((gameWidth / 5) * 3) - ((singularButton.getRegionWidth() / 4) / 2) + 95);
        menubtnY = (((gameHeight / 6) * 4) - 38);

        initializeFonts(new GlyphLayout(), new BitmapFont());

        Gdx.input.setInputProcessor(new Controller(this));

        super.currentState = GameState.LVLFinal_VICTORY;
        Sounds.playMusic(currentState);
    }

    /** Test constructor */
    public GameWin(GameStateManager gsm, World world, FitViewport viewport, Texture texture, GlyphLayout layout,
            BitmapFont font) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.MENU;
        this.viewport = viewport;

        loadResources();

        initializeViewport(this.viewport, 100, 100);
        initializeTextures(texture);
        initializeFonts(layout, font);
    }

    /** Test constructor */
    public GameWin(GameStateManager gsm, World world, FitViewport viewport) {
        // public GameWin(GameStateManager gsm, World world, FitViewport viewport,
        // Texture texture, GlyphLayout layout,
        // BitmapFont font) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.MENU;
        this.viewport = viewport;

        initializeViewport(this.viewport, 100, 100);
        // initializeTextures(texture, texture);
        // initializeFonts(layout, font);
    }

    private void loadResources() {
        // Load the sprite sheet as a Texture
        background_bookretrieved = new Texture(Gdx.files.internal("screens/gamewin_credits/retrieved-book.png"));
        background2_tea1 = new Texture(Gdx.files.internal("screens/gamewin_credits/tea-make-1.png"));
        background3_tea2 = new Texture(Gdx.files.internal("screens/gamewin_credits/tea-make-2.png"));
        background1_balcony = new Texture(Gdx.files.internal("screens/gamewin_credits/balcony-credits.png"));

        // split the sprite sheet into rows of images
        tmp1 = TextureRegion.split(background2_tea1, background2_tea1.getWidth() / FRAME_COLS1,
                background2_tea1.getHeight() / FRAME_ROWS);
        tmp2 = TextureRegion.split(background3_tea2, background3_tea2.getWidth() / FRAME_COLS2,
                background3_tea2.getHeight() / FRAME_ROWS);
        tmp3 = TextureRegion.split(background1_balcony, background1_balcony.getWidth() / FRAME_COLS3,
                background1_balcony.getHeight() / FRAME_ROWS);
        tmp4 = TextureRegion.split(background_bookretrieved, background_bookretrieved.getWidth() / FRAME_COLS3,
                background_bookretrieved.getHeight() / FRAME_ROWS);

        teamakeAnimation1 = new Animation<>(0.5f, tmp1[0]); // Assuming the duration is adequate
        teamakeAnimation2 = new Animation<>(0.4f, tmp2[0]); // Duration adjusted for 12 seconds total
        teadrinkAnimation = new Animation<>(0.5f, tmp3[0]); // Adjusted for 28 seconds total
        bookAnimation = new Animation<>(0.5f, tmp4[0]);
    }

    @Override
    public void update(float dt) {
        creditsLines.update();

        // Calculate position for button
        float x = viewport.getWorldWidth() - margin - buttonWidth;
        float y = viewport.getWorldHeight() - marginHeight;

        // Update the text boxes based on button
        this.textBox.setPosition(x + 50, y + 45);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);
        sb.begin();

        stateTime += Gdx.graphics.getDeltaTime(); // Update state time with the elapsed time since last frame

        // Managing the sequence of animations by checking the time
        if (stateTime <= 30.0f) { // Duration for book retrieved
            bookretrieved = true;
            teamaking1 = false;
            teamaking2 = false;
            teadrinking = false;
            showButton = false;

        } else if (stateTime <= 30.5f) { // Duration for teamakeAnimation1 (these two textureregions only play once)
                                         // lasts for 0.5f
            bookretrieved = false;
            teamaking1 = true;
            teamaking2 = false;
            teadrinking = false;
            showButton = false;
        } else if (stateTime <= 100.5f) { // Next seconds (making tea)
            bookretrieved = false;
            teamaking1 = false;
            teamaking2 = true;
            teadrinking = false;
            showButton = false;

            showText = true;
        } else if (stateTime <= 170.5f) { // Next seconds for teadrinkAnimation
            bookretrieved = false;
            teamaking1 = false;
            teamaking2 = false;
            teadrinking = true;
            showButton = false;
        } else if (stateTime >= 172.5f) {
            teamaking1 = false;
            teamaking2 = false;
            teadrinking = true;
            showButton = true;
        }

        if (bookretrieved) {
            currentFrame = bookAnimation.getKeyFrame(stateTime, true);
        } else if (teamaking1) {
            currentFrame = teamakeAnimation1.getKeyFrame(stateTime - 30f, true);
        } else if (teamaking2) {
            currentFrame = teamakeAnimation2.getKeyFrame(stateTime - 30.5f, true);
        } else if (teadrinking) {
            currentFrame = teadrinkAnimation.getKeyFrame(stateTime - 100.5f, true);
        }

        if (currentFrame != null) {
            sb.draw(currentFrame, 0, 0, gameWidth, gameHeight); // Adjust position as needed
        }
        if (showButton) {

            float[] position = calculateButtonPosition(viewport.getWorldWidth(), viewport.getWorldHeight());

            float[] textMeasurements = calculateTextMeasurements("MENU", textBox.x, textBox.y, textBox.width,
                    textBox.height);

            if (isHovering) {
                sb.draw(singularPushButton, position[0] + 3, position[1] + 4, buttonWidth, buttonHeight);
            } else {
                sb.draw(singularButton, position[0], position[1], buttonWidth, buttonHeight);
            }

            font.getData().setScale(scale);
            font.setColor(Color.BLUE);
            font.draw(sb, "MENU", textMeasurements[0], textMeasurements[1]);
        }

        sb.end();

        creditsLines.draw();
    }

    /**
     * Calculates x and y coordinates for button.
     * 
     * @param width
     * @return
     */
    private float[] calculateButtonPosition(float width, float height) {
        float x = width - margin - buttonWidth;
        float y = height - marginHeight;

        return new float[] { x, y };
    }

    /**
     * Calculates the measurements used to position the text in a given textbox.
     * 
     * @param text
     * @param x
     * @param y
     * @param width
     * @param height
     * @return x and y position for the text to be drawn.
     */
    private float[] calculateTextMeasurements(String text, float x, float y, float width, float height) {
        glyphLayout.setText(font, text);

        float textWidth = glyphLayout.width;
        float textHeight = glyphLayout.height;

        float textX = x + (width - textWidth) / 2;
        float textY = y + (height + textHeight) / 2;

        float[] result = new float[] { textX, textY };

        return result;
    }

    @Override
    public void dispose() {
        background1_balcony.dispose();
        background2_tea1.dispose();
        background3_tea2.dispose();
        singleButton.dispose();
        font.dispose();
    }

    /**
     * Changes the value of the hover boolean.
     * 
     * @param t - new value
     */
    public void setHover(boolean t) {
        this.isHovering = t;
    }

    /**
     * Goes back to the {@link MenuPage}.
     */
    public void backToMenu() {
        dispose();
        world.dispose();
        Sounds.stopMusic();
        gsm.push(new Menu(gsm, new World(new Vector2(0, 0), false)));
    }

    /**
     * Checks if the player clicks the retry button.
     * 
     * @param x - coordinate
     * @param y - coordinate
     * @return true or false
     */
    public boolean pointInButton(float x, float y) {
        if (textBox.contains(x, y)) {
            return true;
        }
        return false;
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

    /**
     * Initialize background and singlebutton textures, and initialize hitbox for
     * the button.
     * 
     * @param texture1
     * @param texture2
     */
    private void initializeTextures(Texture texture) {
        this.singleButton = texture;
        this.singularButton = new TextureRegion(singleButton, (singleButton.getWidth() / 4) * 2, 0,
                (singleButton.getWidth() / 4), singleButton.getHeight());
        this.singularPushButton = new TextureRegion(singleButton, (singleButton.getWidth() / 4) * 3, 0,
                (singleButton.getWidth() / 4), singleButton.getHeight());

        this.textBox = new Rectangle(0, 0, 100, 30);
    }

    /**
     * Initialize glyphLayout and font, and set the font scale.
     * 
     * @param layout
     * @param bitmapFont
     */
    private void initializeFonts(GlyphLayout layout, BitmapFont bitmapFont) {
        glyphLayout = layout;
        font = bitmapFont;
    }

    public Viewport getViewport() {
        return viewport;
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

}
