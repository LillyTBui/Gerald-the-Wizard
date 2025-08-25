package gerald.model.entities;


/**
 * General entity object.
 * Has some properties like x, y, and id.
 */
public class Entity {
    private float x, y;
    private int id;
    private boolean shouldRemove = false;

    /**
     * Creates a new {@link Entity} with given values.
     * 
     * @param x      The x position
     * @param y      The y position
     * @param id     The id of the {@link Entity}
     */
    public Entity(float x, float y, int id) {
        this.x = x;
        this.y = y;
        this.id = id;
    }

    public float getXPosition(){
        return this.x;
    }

    public float getYPosition(){
        return this.y;
    }

    public int getId(){
        return this.id;
    }

    public void remove() {
        this.shouldRemove = true;
    }

    public boolean getRemove() {
        return this.shouldRemove;
    } 
}
