package gerald.model.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.utils.CreateBody;

public class Door extends Entity {
    private TextureRegion spriteSheet;
    private TextureRegion openSheet;
    private Body doorBody;
    private boolean open = false;

    public Door(World world, float x, float y, int id) {
        super(x, y, id);

        createDoorBox(world);
    }

    public Body getBody() {
        return this.doorBody;
    }

    public void draw(SpriteBatch sb) {
        sb.draw(spriteSheet, this.doorBody.getPosition().x * Constants.PPM - 8, this.doorBody.getPosition().y * Constants.PPM - 8);
    }

    public void openDoor(){
        this.spriteSheet = openSheet;
        this.open = true;
    }

    public boolean isOpen(){
        return this.open;
    }
    

    /**
     * Create body for door
     * 
     * @param world - our box2d world
     */
    private void createDoorBox(World world) {
        this.doorBody = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                60, 6, true, (short) Constants.BIT_DOOR, (short) (Constants.BIT_PLAYER));
    }
    
}
