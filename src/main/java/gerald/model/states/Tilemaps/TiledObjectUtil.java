package gerald.model.states.Tilemaps;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.Constants;

/**
 * Parses all tile objects from our map and turn them into box2d objects.
 * <p>
 * <h4>SOURCE CODE:</h4>
 * <ul>
 * <li>Author: Conner Anderson</li>
 * <li>Date: 7.mars 2015</li>
 * <li>Title: LibGDX - Box2D/TiledMap - Parsing an Object Layer From TiledMap
 * (Part 3)</li>
 * <li>URL:
 * https://www.youtube.com/watch?v=BcbjBEnIWKU</li>
 * </ul>
 * </p>
 */
public class TiledObjectUtil {
    /**
     * Parse tile objects into box2d objects.
     * 
     * @param world
     * @param objects
     */
    public static void parseTiledObjectLayer(World world, MapObjects objects) {
        for (MapObject object : objects) {
            Shape shape;
            if (object instanceof PolygonMapObject) {
                shape = getPolygon((PolygonMapObject) object);
                Body body;
                BodyDef bdef = new BodyDef();
                bdef.type = BodyDef.BodyType.StaticBody; // static type because we don't want it to move
                body = world.createBody(bdef);
                FixtureDef fixtureDef = new FixtureDef();
                fixtureDef.shape = shape;
                fixtureDef.density = 1.0f;
                fixtureDef.filter.categoryBits = Constants.BIT_WALL; // is a
                fixtureDef.filter.maskBits = (Constants.BIT_ENEMY | Constants.BIT_PLAYER | Constants.BIT_SPELL); // collides with
                body.createFixture(fixtureDef);
                shape.dispose();
            }
        }
    }
    
    /**
     * Creates a polygon shape to be used in our box2d world.
     * 
     * <p>
     * <h4>SOURCE CODE:</h4>
     * <ul>
     * <li>Author: toucansham</li>
     * <li>Date: 19.07.2014</li>
     * <li>Title: Tiled Polygon to Box2D PolygonShape</li>
     * <li>URL:
     * https://www.reddit.com/r/libgdx/comments/2b2a71/tiled_polygon_to_box2d_polygonshape/</li>
     * </ul>
     * </p>
     * 
     * @param polygonObject
     * @return Polygon shape
     */
    private static Shape getPolygon(PolygonMapObject polygonObject) {

        Polygon polygon = polygonObject.getPolygon();
        PolygonShape polygonShape = new PolygonShape();
        float[] vertices = polygon.getVertices();

        for (int i = 0; i < vertices.length; i += 2) {
            vertices[i] = (polygon.getX() + vertices[i]) / Constants.PPM;
            vertices[i + 1] = (polygon.getY() + vertices[i + 1]) / Constants.PPM;
        }

        polygonShape.set(vertices);
        return polygonShape;
    }
}
