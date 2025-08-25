package gerald.model.entities.pickup;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;
import gerald.utils.CreateBody;

public class Book extends Entity {

    private Texture sprite;
    private Body bBook;
    
    public Book(World world, float x, float y) {
        super(x, y, 0);

        sprite = new Texture(Gdx.files.internal("entities/book/33.png"));
        
        createBookBody(world);
    }


    /**
     * Draws the Book
     * @param sb the spriteBatch for the Book
     */
    public void draw(SpriteBatch sb) {
        sb.draw(sprite, this.bBook.getPosition().x * Constants.PPM-5, 
                this.bBook.getPosition().y * Constants.PPM-5, 10, 10);
    }

    /**
     * Disposes of the sprite for the Book
     */
    public void dispose() {
        sprite.dispose();
    }

    /**
     * Gets the body of the Book
     */
    public Body getBody() {
        return this.bBook;
    }

    /**
     * Creates the body of the book
     * @param world
     */
    protected void createBookBody(World world) {
        this.bBook = CreateBody.createBox(world, (Entity) this, (int) getXPosition(), (int) getYPosition(),
                10, 10, true, (short) Constants.BIT_WAND_OR_BOOK, (short) (Constants.BIT_PLAYER));
    }
    
}
