package gerald.model.states.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import gerald.controller.Controller;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.utils.Sounds;

public class GameOver extends Screen {
    private FitViewport viewport;
    private GlyphLayout glyphLayout;
    private BitmapFont font;

    private Texture background;
    private Texture singleButton;
    private TextureRegion singularButton;
    private TextureRegion singularButtonActive;
    private boolean isHovering = false;

    private Rectangle textBox;

    private int margin = 80;
    private int buttonSize = 230;

    public GameOver(GameStateManager gsm, World world) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.GAME_OVER;
        Sounds.playMusic(currentState);

        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        initializeViewport(new FitViewport(width, height), width, height);

        resetCamera(viewport.getWorldWidth(), viewport.getWorldHeight());

        // THE RESOURCES
        initializeTextures(new Texture("screens/gameOver/gameover.png"),
                new Texture(Gdx.files.internal("screens/menu/buttons-singular.png")));

        initializeFonts(new GlyphLayout(), new BitmapFont());

        Gdx.input.setInputProcessor(new Controller(this));
    }

    /** Test constructor */
    public GameOver(GameStateManager gsm, World world, FitViewport viewport, Texture texture, GlyphLayout layout,
            BitmapFont font) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.MENU;
        this.viewport = viewport;

        initializeViewport(this.viewport, 100, 100);
        initializeTextures(texture, texture);
        initializeFonts(layout, font);
    }

    @Override
    public void update(float dt) {
        // Calculate position for button
        float x = viewport.getWorldWidth() - margin - buttonSize;
        float y = margin;

        // Update the text boxes based on button
        this.textBox.setPosition(x + 50, y + 45);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);

        float[] position = calculateButtonPosition(viewport.getWorldWidth());

        float[] textMeasurements = calculateTextMeasurements("RETRY", textBox.x, textBox.y, textBox.width,
                textBox.height);

        sb.begin();
        sb.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        drawButton(sb, position[0], position[1]);

        font.draw(sb, "RETRY", textMeasurements[0], textMeasurements[1]);
        sb.end();
    }

    /**
     * Draw button based on hovering.
     * 
     * @param sb
     * @param x
     * @param y
     */
    private void drawButton(SpriteBatch sb, float x, float y) {
        // draw buttons based on the active button
        if (isHovering) {
            sb.draw(singularButtonActive, x + 3, y + 4, 200, 100);
        } else {
            sb.draw(singularButton, x, y, 200, 100);
        }
    }

    /**
     * Calculates x and y coordinates for button.
     * 
     * @param width
     * @return
     */
    private float[] calculateButtonPosition(float width) {
        float x = width - margin - buttonSize;
        float y = margin;

        return new float[] { x, y };
    }

    @Override
    public void dispose() {
        background.dispose();
        singleButton.dispose();
        font.dispose();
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

    /**
     * Initialize background and singlebutton textures, and initialize hitbox for
     * the button.
     * 
     * @param texture1
     * @param texture2
     */
    private void initializeTextures(Texture texture1, Texture texture2) {
        this.background = texture1;
        this.singleButton = texture2;
        this.singularButton = new TextureRegion(singleButton, (singleButton.getWidth() / 4) * 2, 0,
                (singleButton.getWidth() / 4), singleButton.getHeight());
        this.singularButtonActive = new TextureRegion(singleButton, (singleButton.getWidth() / 4) * 3, 0,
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
        this.font.getData().setScale(1.4f);
    }
    
    /**
     * Goes back to the {@link Menu}.
     */
    public void backToMenu() {
        dispose();
        gsm.pop();
        World world = new World(new Vector2(0, 0), false);
        Sounds.stopMusic();
        gsm.push(new Menu(gsm, world));
    }

    public Viewport getViewport() {
        return viewport;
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

    /**
     * Checks if the player clicks a specific button.
     * 
     * @param x    - coordinate
     * @param y    - coordinate
     * @param name of button
     * @return true or false
     */
    public boolean pointInButton(float x, float y) {
        if (this.textBox.contains(x, y)) {
            return true;
        }

        return false;
    }

    /**
     * Changes the value of the hover boolean.
     * 
     * @param t - new value
     */
    public void setHover(boolean t) {
        this.isHovering = t;
    }
}