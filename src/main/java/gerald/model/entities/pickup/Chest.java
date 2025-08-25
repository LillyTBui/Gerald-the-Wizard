package gerald.model.entities.pickup;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.utils.CreateBody;

public class Chest extends Entity {
    private TextureRegion spriteSheet;
    private TextureRegion openSheet;
    private Body bChest;
    private boolean open = false;

    public Chest(World world, int x, int y, int id) {
        super(x, y, id);

        Texture texture = new Texture(Gdx.files.internal("utils/treasure_chests.png"));
        
        this.spriteSheet = new TextureRegion(texture, 0, 192, 32, 32);
        this.openSheet = new TextureRegion(texture, 0, 224, 32, 32);

        createChest(world);
    }

    /**
     * Draws the chest
     * 
     * @param sb
     */
    public void draw(SpriteBatch sb) {
        sb.draw(spriteSheet, this.bChest.getPosition().x * Constants.PPM - 10,
                this.bChest.getPosition().y * Constants.PPM - 10, 20, 20);
    }

    /**
     * Get body of the {@link Chest}.
     * 
     * @return body
     */
    public Body getBody() {
        return this.bChest;
    }

    /**
     * Used to know if {@link Chest} is open or not.
     * 
     * @return true or false
     */
    public boolean isOpen() {
        return this.open;
    }

    /**
     * Open the {@link Chest} and change sprite sheet.
     */
    public void openChest() {
        this.spriteSheet = openSheet;
        this.open = true;
    }

    /**
     * Create body for chest
     * 
     * @param world - our box2d world
     */
    private void createChest(World world) {
        this.bChest = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                14, 14, true, (short) Constants.BIT_OBJECT, (short) (Constants.BIT_PLAYER));
    }
}
