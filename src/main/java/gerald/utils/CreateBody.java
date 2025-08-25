package gerald.utils;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;
import gerald.model.entities.Entity;

/**
 * Create body and its box used for collision, and put it into the box2d world.
 * Add filtering to decide what collide with what.
 * 
 * <p>
 * <h4>SOURCE CODE:</h4>
 * <ul>
 * <li>Author: Conner Anderson</li>
 * <li>Date: 12.04.2015</li>
 * <li>Title: LibGDX - Box2D - Collision Filtering</li>
 * <li>URL:
 * https://www.youtube.com/watch?v=IIZ7XI6L7IA&list=PLD_bW3UTVsElsuvyKcYXHLnWb8bD0EQNI&index=8</li>
 * </ul>
 */
public class CreateBody {

    /**
     * Creates body and its box for an entity.
     * 
     * @param world - our 2D world
     * @param entity
     * @param x 
     * @param y
     * @param width
     * @param height
     * @param isStatic - decides if it can be affected by gravity
     * @param cBits - tells who it is
     * @param mBits - tells which entities it collides with
     * @return body of the entity
     */
    public static Body createBox(World world, Entity entity, int x, int y, int width, int height, boolean isStatic,
            short cBits,
            short mBits) {

        BodyDef bodyDef = new BodyDef();
        bodyDef.fixedRotation = true;
        bodyDef.position.set(x / Constants.PPM, y / Constants.PPM);

        if (isStatic) {
            bodyDef.type = BodyDef.BodyType.StaticBody;
        } else {
            bodyDef.type = BodyDef.BodyType.DynamicBody;
        }

        PolygonShape shape = new PolygonShape();
        shape.setAsBox(width / 2 / Constants.PPM, height / 2 / Constants.PPM);

        // FixtureDef sets collision properties of a body
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1.0f;
        fixtureDef.filter.categoryBits = cBits; // is a
        fixtureDef.filter.maskBits = mBits; // collides with

        Body body = world.createBody(bodyDef);
        Fixture fixture = body.createFixture(fixtureDef);
        fixture.setUserData(entity);

        return body;
    }
}