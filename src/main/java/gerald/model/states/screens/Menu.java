package gerald.model.states.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import gerald.controller.Controller;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.model.states.levels.Tutorial;
import gerald.utils.Sounds;

public class Menu extends Screen {
    private FitViewport viewport;
    private GlyphLayout glyphLayout;
    private BitmapFont font;

    private Texture background;
    private Texture menuButtonsTexture;
    private TextureRegion menuButtons;
    private TextureRegion settingsButtonActive;
    private TextureRegion startButtonActive;
    private TextureRegion exitButtonActive;

    private Rectangle settingsBox;
    private Rectangle startBox;
    private Rectangle exitBox;

    private boolean settingsHover = false;
    private boolean startHover = false;
    private boolean exitHover = false;

    private int margin = 50;
    private int menuButtonSize = 230;

    public Menu(GameStateManager gsm, World world) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.MENU;
        Sounds.playMusic(currentState);

        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        initializeViewport(new FitViewport(width, height), width, height);

        resetCamera(viewport.getWorldWidth(), viewport.getWorldHeight());

        initializeTextures(new Texture(Gdx.files.internal("screens/menu/buttons-menu.png")),
                new Texture("screens/menu/menu-page.png"));

        initializeFonts(new GlyphLayout(), new BitmapFont());

        Gdx.input.setInputProcessor(new Controller(this));
    }

    /** Test constructor */
    public Menu(GameStateManager gsm, World world, FitViewport viewport, Texture texture, GlyphLayout layout,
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
        // Calculate position for menuButtons
        float menuButtonsX = viewport.getWorldWidth() - margin - menuButtonSize;
        float menuButtonsY = margin;

        // Update the text boxes based on menuButtons
        this.settingsBox.setPosition(menuButtonsX + 65, menuButtonsY + 160);
        this.startBox.setPosition(menuButtonsX + 65, menuButtonsY + 110);
        this.exitBox.setPosition(menuButtonsX + 65, menuButtonsY + 50);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);

        float[] position = calculateButtonPosition(viewport.getWorldWidth());

        // Calculate text measurements
        float[] settingsMeasurements = calculateTextMeasurements("SETTINGS", settingsBox.x, settingsBox.y,
                settingsBox.width, settingsBox.height);
        float[] startMeasurements = calculateTextMeasurements("START", startBox.x, startBox.y, startBox.width,
                startBox.height);
        float[] exitMeasurements = calculateTextMeasurements("EXIT", exitBox.x, exitBox.y, exitBox.width,
                exitBox.height);

        sb.begin();
        sb.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        drawButton(sb, position[0], position[1]);

        // Draw text
        font.draw(sb, "SETTINGS", settingsMeasurements[0], settingsMeasurements[1]);
        font.draw(sb, "START", startMeasurements[0], startMeasurements[1]);
        font.draw(sb, "EXIT", exitMeasurements[0], exitMeasurements[1]);
        sb.end();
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

    @Override
    public void dispose() {
        background.dispose();
        menuButtonsTexture.dispose();
        font.dispose();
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
     * Initialize background and menubutton textures, and initialize each hitbox for
     * buttons.
     * 
     * @param texture1
     * @param texture2
     */
    private void initializeTextures(Texture texture1, Texture texture2) {
        this.menuButtonsTexture = texture1;
        this.background = texture2;

        // Here, we get the smaller regions of the texture singleButton are set
        this.menuButtons = new TextureRegion(menuButtonsTexture, 0, 0, (menuButtonsTexture.getWidth() / 8),
                menuButtonsTexture.getHeight());
        this.settingsButtonActive = new TextureRegion(menuButtonsTexture, ((menuButtonsTexture.getWidth() / 8) - 10), 0,
                (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());
        this.startButtonActive = new TextureRegion(menuButtonsTexture, (((menuButtonsTexture.getWidth() / 8) * 2) - 40),
                0, (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());
        this.exitButtonActive = new TextureRegion(menuButtonsTexture, (((menuButtonsTexture.getWidth() / 8) * 3) - 49),
                0, (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());

        this.settingsBox = new Rectangle(0, 0, 100, 30);
        this.startBox = new Rectangle(0, 0, 100, 30);
        this.exitBox = new Rectangle(0, 0, 100, 30);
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
     * Draw button based on active button.
     * 
     * @param sb
     * @param x
     * @param y
     */
    private void drawButton(SpriteBatch sb, float x, float y) {
        if (settingsHover) {
            sb.draw(settingsButtonActive, x + 1, y - 1,
                    menuButtonSize, menuButtonSize);
        } else if (startHover) {
            sb.draw(startButtonActive, x - 2, y, menuButtonSize,
                    menuButtonSize);
        } else if (exitHover) {
            sb.draw(exitButtonActive, x + 3, y - 1, menuButtonSize,
                    menuButtonSize);
        } else {
            sb.draw(menuButtons, x, y, menuButtonSize,
                    menuButtonSize);
        }
    }

    /**
     * Calculates x and y coordinates for button.
     * 
     * @param width
     * @return
     */
    private float[] calculateButtonPosition(float width) {
        float x = width - margin - menuButtonSize;
        float y = margin;

        return new float[] { x, y };
    }

    /**
     * Checks if the player clicks a specific button.
     * 
     * @param x    - coordinate
     * @param y    - coordinate
     * @param name of button
     * @return true or false
     */
    public boolean pointInButton(float x, float y, String name) {
        if (name == "settings" && this.settingsBox.contains(x, y)) {
            return true;
        }

        if (name == "start" && this.startBox.contains(x, y)) {
            return true;
        }

        if (name == "exit" && this.exitBox.contains(x, y)) {
            return true;
        }
        return false;
    }

    /**
     * Starts the game by pushing the {@link Tutorial} state.
     */
    public void startGame() {
        dispose();
        gsm.pop();
        Sounds.stopMusic();
        gsm.push(new GameLore(gsm, world));
    }
        /**
     * Goes to the settings, where the user can choose left or right settings (if they need WASD keys or not)
     */
    public void goToSettings(){
        dispose();
        Sounds.stopMusic();
        gsm.push(new MenuSettings(gsm, world));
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
     * Changes the value of the hover booleans.
     * 
     * @param button - that is hovered
     */
    public void setHover(String button) {
        switch (button) {
            case "settings":
                this.settingsHover = true;
                break;
            case "start":
                this.startHover = true;
                break;
            case "exit":
                this.exitHover = true;
                break;
            default:
                this.settingsHover = false;
                this.startHover = false;
                this.exitHover = false;
                break;
        }
    }
}
