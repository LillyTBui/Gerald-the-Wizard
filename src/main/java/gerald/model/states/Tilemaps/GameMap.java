package gerald.model.states.Tilemaps;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.states.GameState;

public class GameMap {
  private TiledMap tiledMap;
  // needed to render a tiled map and its layers
  private OrthogonalTiledMapRenderer tiledMapRenderer;

  public GameMap(World world) {

    if (GameState.state == GameState.TUT) {
      tiledMap = new TmxMapLoader().load("lvl0/lvl0.tmx");
    }
    else if (GameState.state == GameState.LVL1) {
      tiledMap = new TmxMapLoader().load("lvl1/lvl1.tmx");
      TiledObjectUtil.parseTiledObjectLayer(world, tiledMap.getLayers().get("collision.layer").getObjects());
    }
    else if (GameState.state == GameState.LVL2) {
      tiledMap = new TmxMapLoader().load("lvl2/lvl2.tmx");
    }
    else if (GameState.state == GameState.LVL3) {
      tiledMap = new TmxMapLoader().load("lvl3/lvl3.tmx");
    }
    else if (GameState.state == GameState.LVL4) {
      tiledMap = new TmxMapLoader().load("lvl4/lvl4.tmx");
    }
    else if (GameState.state == GameState.LVLFinal_BOSS || GameState.state == GameState.LVLFinal_VICTORY) {
      tiledMap = new TmxMapLoader().load("lvlFinal/lvlFinal.tmx");
    }

    tiledMapRenderer = new OrthogonalTiledMapRenderer(tiledMap);
    // parse collision layer into box2d objects
    TiledObjectUtil.parseTiledObjectLayer(world, tiledMap.getLayers().get("collision-layer").getObjects());
  }

  /**
   * Render the tiled map and sets the view on the map to use the game camera.
   * 
   * @param camera - Game camera
   * @param sb     - Spriteatch
   */
  public void render(OrthographicCamera camera, SpriteBatch sb) {
    this.tiledMapRenderer.setView(camera);
    this.tiledMapRenderer.render();
  }

  /**
   * Dispose the tiled map after use.
   */
  public void dispose() {
    tiledMap.dispose();
  }

  public TiledMap getMap() {
    return this.tiledMap;
  }
}
