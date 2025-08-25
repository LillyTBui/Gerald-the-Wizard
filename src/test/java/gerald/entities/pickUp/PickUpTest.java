package gerald.entities.pickUp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import gerald.model.entities.pickup.HealthPotion;
import gerald.model.entities.pickup.Wand;
import gerald.model.entities.pickup.Book;
import gerald.model.entities.player.Player;
import gerald.model.states.levels.Tutorial;

public class PickUpTest {



  @Test
  public void sanityTestWand() {
      World world = new World(new Vector2(0, 0), false);
      Wand wand = new Wand(world, 250, 200, 0, false);

      // Position
      assertEquals(250, wand.getXPosition());
      assertEquals(200, wand.getYPosition());
  }

  @Test
  public void sanityTestPotion() {
    World world = new World(new Vector2(0, 0), false);
    HealthPotion potion = new HealthPotion(world,  250, 200, 0);

    // Position
    assertEquals(250, potion.getXPosition());
    assertEquals(200, potion.getYPosition());
  }

  @Test
  public void sanityTestBook() {
    World world = new World(new Vector2(0, 0), false);
    Book book = new Book(world,  250, 200);

    // Position
    assertEquals(250, book.getXPosition());
    assertEquals(200, book.getYPosition());
  }

/*
  @Test
  public void uppickingPotion() {
    World world = new World(new Vector2(0, 0), false);
    HealthPotion potion = new HealthPotion(world,  250, 200, 0, false);
    //Player player = new Player(world, 250, 200, 0, 10000, null, false);
    
    ((LEVELS) this.currentState).setPickUpPotion(true);

    // Position
    assertEquals(250, potion.getXPosition());
    assertEquals(200, potion.getYPosition());
    //assertEquals(250, player.getXPosition());
    //assertEquals(200, player.getYPosition());

    assertNotEquals(250, potion.getXPosition());
    assertNotEquals(200, potion.getYPosition());

  } */


}
