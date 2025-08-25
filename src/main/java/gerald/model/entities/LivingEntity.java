package gerald.model.entities;

import java.lang.annotation.Target;

import javax.lang.model.element.ElementKind;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import gerald.model.Constants;

public class LivingEntity extends Entity{

    private int health;

    protected TextureRegion barBox;
    protected TextureRegion barBoxRed;
    protected int barWidth;
    protected int fullBarWidth;
    protected int barHeight = 10;
    protected float barScale = 0.2f; // used to scale the size of the bar
    protected int diff = (int) (100 * barScale) / 2; // used to center the bar

    public LivingEntity(float x, float y, int id, int health) {
        super(x, y, id);
        this.health = health;

        Texture barTexture = new Texture(Gdx.files.internal("entities/green_bar.png"));
        Texture barTextureRed = new Texture(Gdx.files.internal("entities/red_bar.png"));
        this.barBox = new TextureRegion(barTexture, barTexture.getWidth() / 2, 0, barTexture.getWidth() / 2,
                barTexture.getHeight());
        this.barBoxRed = new TextureRegion(barTextureRed, barTexture.getWidth() / 2, 0, barTexture.getWidth() / 2,
                barTexture.getHeight());
    }

    /**
     * Constructor used for testing.
     * 
     * @param x
     * @param y
     * @param id
     * @param health
     * @param test
     */
    public LivingEntity(float x, float y, int id, int health, boolean test) {
        super(x, y, id);
        this.health = health;

        this.barBox = null;
        this.barBoxRed = null;
    }

    /**
     * Gets the health-value of the LivingEntity
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health-value of the LivingEntity as the given int value
     * 
     * @param the value to set as the health
     */
    private void setHealth(int health) {
        this.health = health;
    }

    /**
     * Reduces the health value based on the value of the damage taken
     * 
     * @param damage int representing how much to reduce the health
     */
    public void reduceHealth(int damage) {
        int currentHP = this.health;
        if (currentHP > 0 && (currentHP - damage > 0)) {
            setHealth(currentHP - damage);
        } else {
            setHealth(0);
        }
    }

    /**
     * Sets the health to it's max. Only to be used with integers representing 
     * the entity's max health (Constants)
     * 
     * @param fullHP
     */
    public void setFullHealth(int fullHP) {
        this.health = fullHP;
    }
}
