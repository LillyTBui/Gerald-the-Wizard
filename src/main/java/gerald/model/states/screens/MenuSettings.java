package gerald.model.states.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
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
import gerald.controller.KeyboardState;
import gerald.model.Constants;
import gerald.model.states.GameState;
import gerald.model.states.GameStateManager;
import gerald.utils.Sounds;

public class MenuSettings extends Screen{
    private FitViewport viewport;
    private GlyphLayout glyphLayout;
    private BitmapFont font = new BitmapFont();

    private Texture background;
    private Texture menuButtonsTexture;
    private TextureRegion menuButtons;
    private TextureRegion leftSettingsButtonActive;
    private TextureRegion rightSettingsButtonActive;
    private TextureRegion menuButtonActive;
    private Texture textbox;
    private TextureRegion infobox;

    private Rectangle leftSettingsBox;
    private Rectangle rightSettingsBox;
    private Rectangle menuBox;

    private boolean leftSettingsHover = false;
    private boolean rightSettingsHover = false;
    private boolean menuHover = false;

    private int menubtnSize = 230;
    private int margin = 50;

    public MenuSettings(GameStateManager gsm, World world) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.SETTINGS;
        Sounds.playMusic(currentState);

        int width = Gdx.graphics.getWidth();
        int height = Gdx.graphics.getHeight();
        initializeViewport(new FitViewport(width, height), width, height);

        resetCamera(viewport.getWorldWidth(), viewport.getWorldHeight());

        initializeTextures(new Texture(Gdx.files.internal("screens/menu/buttons-menu.png")),
                new Texture("screens/menu/settings-page.png"), new Texture(Gdx.files.internal("utils/textBox.png")));

        initializeFonts(new GlyphLayout(), new BitmapFont());

        Gdx.input.setInputProcessor(new Controller(this));
    }

    /** Test constructor */
    public MenuSettings(GameStateManager gsm, World world, FitViewport viewport, Texture texture, GlyphLayout layout, BitmapFont font) {
        super(gsm);
        super.world = world;
        super.currentState = GameState.MENU;
        this.viewport = viewport;

        initializeViewport(this.viewport, 100, 100);
        initializeTextures(texture, texture, texture);
        initializeFonts(layout, font);
    }


    
    @Override
    public void update(float dt) {
        // Calculate position for menuButtons
        float menuButtonsX = viewport.getWorldWidth() - margin - menubtnSize;
        float menuButtonsY = margin;

        // Update the text boxes based on menuButtons
        this.leftSettingsBox.setPosition(menuButtonsX + 65, menuButtonsY + 160);
        this.rightSettingsBox.setPosition(menuButtonsX + 65, menuButtonsY + 110);
        this.menuBox.setPosition(menuButtonsX + 65, menuButtonsY + 50);

    }

    @Override
    public void render(SpriteBatch sb) {
       
        sb.setProjectionMatrix(cam.combined);

        float[] position = calculateButtonPosition(viewport.getWorldWidth());

        // Calculate text measurements
        float[] settingsMeasurements = calculateTextMeasurements("LEFT", leftSettingsBox.x, leftSettingsBox.y,
                leftSettingsBox.width, leftSettingsBox.height);
        float[] startMeasurements = calculateTextMeasurements("RIGHT", rightSettingsBox.x, rightSettingsBox.y, rightSettingsBox.width,
                rightSettingsBox.height);
        float[] exitMeasurements = calculateTextMeasurements("MENU", menuBox.x, menuBox.y, menuBox.width,
                menuBox.height);

        sb.begin();
        sb.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        drawButton(sb, position[0], position[1]);

        // Draw text
        font.draw(sb, "LEFT", settingsMeasurements[0], settingsMeasurements[1]);
        font.draw(sb, "RIGHT", startMeasurements[0], startMeasurements[1]);
        font.draw(sb, "MENU", exitMeasurements[0], exitMeasurements[1]);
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
    private void initializeTextures(Texture texture1, Texture texture2, Texture texture3) {
        this.menuButtonsTexture = texture1;
        this.background = texture2;
        this.textbox = texture3;

        // Here, we get the smaller regions of the texture singleButton are set
        this.menuButtons = new TextureRegion(menuButtonsTexture, 0, 0, (menuButtonsTexture.getWidth() / 8),
                menuButtonsTexture.getHeight());
        this.leftSettingsButtonActive = new TextureRegion(menuButtonsTexture, ((menuButtonsTexture.getWidth() / 8) - 10), 0,
                (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());
        this.rightSettingsButtonActive = new TextureRegion(menuButtonsTexture, (((menuButtonsTexture.getWidth() / 8) * 2) - 40),
                0, (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());
        this.menuButtonActive = new TextureRegion(menuButtonsTexture, (((menuButtonsTexture.getWidth() / 8) * 3) - 49),
                0, (menuButtonsTexture.getWidth() / 8), menuButtonsTexture.getHeight());
        this.infobox = new TextureRegion(textbox, (textbox.getWidth()/2), 0, (textbox.getWidth()/2), textbox.getHeight());

        this.leftSettingsBox = new Rectangle(0, 0, 100, 30);
        this.rightSettingsBox = new Rectangle(0, 0, 100, 30);
        this.menuBox = new Rectangle(0, 0, 100, 30);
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
        font.setColor(Color.PURPLE);
    }

    /**
     * Draw button based on active button.
     * 
     * @param sb
     * @param x
     * @param y
     */
    private void drawButton(SpriteBatch sb, float x, float y) {
        if (leftSettingsHover) {
            sb.draw(leftSettingsButtonActive, x + 1, y - 1,
            menubtnSize, menubtnSize);  
            sb.draw(infobox, 380,300, 225, 100);
            font.draw(sb, "move by WASD", 420, 360);
        } else if (rightSettingsHover) {
            sb.draw(rightSettingsButtonActive, x - 2, y, menubtnSize,
            menubtnSize);
            sb.draw(infobox, 380,300, 225, 100);
            font.draw(sb, "move by arrows", 420, 360);
       
        } else if (menuHover) {
            sb.draw(menuButtonActive, x + 3, y - 1, menubtnSize,
            menubtnSize);
        } else {
            sb.draw(menuButtons, x, y, menubtnSize,
            menubtnSize);
        }

    }

    /**
     * Calculates x and y coordinates for button.
     * 
     * @param width
     * @return
     */
    private float[] calculateButtonPosition(float width) {
        float x = width - margin - menubtnSize;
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
        if (name == "left" && this.leftSettingsBox.contains(x, y)) {
            return true;
        }

        if (name == "right" && this.rightSettingsBox.contains(x, y)) {
            return true;
        }

        if (name == "menu" && this.menuBox.contains(x, y)) {
            return true;
        }
        return false;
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
     * changes the settings to left handed settings (moving by WASD)
     */
    public void setLeftSettings() {
        Constants.keyboardSettings = KeyboardState.LEFT;
    }

    /**
     * changes the settings to right handed settings (moving by arrows)
     */
    public void setRightSettings() {
        Constants.keyboardSettings = KeyboardState.RIGHT;
       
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
            case "left":
                this.leftSettingsHover = true;
                break;
            case "right":
                this.rightSettingsHover = true;
                break;
            case "menu":
                this.menuHover = true;
                break;
            default:
                this.leftSettingsHover = false;
                this.rightSettingsHover = false;
                this.menuHover = false;
                break;
        }
    }
}